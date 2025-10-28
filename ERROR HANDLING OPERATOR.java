<<<<<<< HEAD
console.log("⿧ ERROR HANDLING OPERATOR:");
const { catchError } = require('rxjs/operators');
from([10, 5, 0, 2])
  .pipe(
    map(x => 10 / x),
    catchError(err => {
      console.log("Error handled:", err.message);
      return of(-1);
    })
  )
=======
console.log("⿧ ERROR HANDLING OPERATOR:");
const { catchError } = require('rxjs/operators');
from([10, 5, 0, 2])
  .pipe(
    map(x => 10 / x),
    catchError(err => {
      console.log("Error handled:", err.message);
      return of(-1);
    })
  )
>>>>>>> 031d4b6181fe84d20ba6e45ad8ad12c2df24ef71
  .subscribe(x => console.log("Output:", x));