// authentication middleware
const API_TOKEN = process.env.API_TOKEN;

function authenticate(req, res, next) {
  let token = req.headers['authorization'];
  if (!token) {
    return res.status(401).json({ error: 'Missing authorization header' });
  }
  if (token !== `Bearer ${API_TOKEN}`) {
    req.authenticated = false;
    return res.status(401).json({ error: 'Invalid token' });
  }
  req.authenticated = true;
  next();
}

module.exports = { authenticate, API_TOKEN };
