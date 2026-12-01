module.exports = (err, req, res, next) => {
  const statusCode = err.statusCode || err.status || 500;
  const message = err.message || 'Internal Server Error';

  const errorResponse = {
    success: false,
    status: statusCode,
    message,
    error: message,
  };

  console.error(`[Error ${statusCode}] ${message}`);
  if (err.details) {
    console.error('Details:', err.details);
  }

  res.status(statusCode).json(errorResponse);
};
