FROM node:18

WORKDIR /app

COPY app/package.json ./

RUN npm install

COPY app ./

EXPOSE 80

RUN npm run build

CMD ["npm", "start"]
