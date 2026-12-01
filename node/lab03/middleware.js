export const cheapTours = (req, res, next) => {
    req.query.limit = '5';
    req.query.sort = 'price';
    req.query.fields = 'name,price,ratingsAverage,summary,difficulty';
    next();
};