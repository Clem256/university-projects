FROM node:22-alpine AS builder
# Proxy HTTP : les runners Kaniko de la forge n'ont pas d'acces direct
# au net, il faut passer par proxy.example.com:3128. Ces ARG sont
# renseignes depuis le pipeline via --build-arg. En local (docker build
# hors forge), on les laisse vides et Docker ignore simplement.
ARG HTTP_PROXY=""
ARG HTTPS_PROXY=""
ENV http_proxy=$HTTP_PROXY \
    https_proxy=$HTTPS_PROXY \
    HTTP_PROXY=$HTTP_PROXY \
    HTTPS_PROXY=$HTTPS_PROXY
WORKDIR /app
# Dependances systeme pour compiler better-sqlite3 si le prebuilt binary
# n'est pas trouve. Sur alpine il faut aussi libc-dev (headers musl).
RUN apk add --no-cache python3 make g++ libc-dev
# Copie des manifests en premier : permet de profiter du cache Docker
# sur cette couche tant que package.json/package-lock.json ne changent pas.
COPY package.json ./
# --omit=dev : on n'installe pas les devDependencies (eslint, mocha, etc.)
RUN npm install --omit=dev
# Code applicatif (copie apres les deps pour que les changements de code
# n'invalident pas le cache des deps)
COPY src ./src
# ============================================================
# Stage runtime : image finale minimale
# ============================================================
# Pas besoin du proxy : aucune operation reseau a ce stade.
FROM node:22-alpine
WORKDIR /app
# User non-root : bonne pratique securite, limite l'impact d'une RCE
RUN addgroup -g 1001 -S nodejs && adduser -S cafe -u 1001 -G nodejs
# Copie du node_modules compile + code
COPY --from=builder --chown=cafe:nodejs /app/node_modules ./node_modules
COPY --from=builder --chown=cafe:nodejs /app/src ./src
COPY --chown=cafe:nodejs package.json ./
USER cafe
# Le port est configurable via la variable d'env PORT (cf src/config.js)
EXPOSE 3000
# Pas de npm start : on appelle node directement pour que les signaux
# (SIGTERM notamment) soient transmis proprement au process Node.
CMD ["node", "src/index.js"]