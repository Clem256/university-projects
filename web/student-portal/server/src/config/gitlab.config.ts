export const GITLAB_CONFIG = {
  baseUrl: 'https://gitlab.example.com',
  clientId: process.env.GITLAB_APPLICATION_ID!,
  clientSecret: process.env.GITLAB_SECRET!,
  redirectUri: `${process.env.API_URL}/auth/gitlab/callback`,
} as const;
