// "this" in JS
// const student = {
//     name: "shraddha",
//     age: 23,
//     eng: 95,
//     math:93,
//     getAvg() {
//         console.log(this); // This refers to object executing the current piece of code
//         let avg = (this.eng + this.math) / 2;
//         console.log(`${this.name} got avg marks = ${avg}`);
//     }
// } // : alert("hekki") : this also stores window object y default

// Try and Catch : Try Block - error, then Catch is executed
// try {
//     console.log(a);
// } // Only try not possible: error
// catch(err) {
//     console.log("Caught an error.. a is not defined")
//     console.log(err);
// }
// If Try don't throw error then catch is not executed

// Arrow Function : Define Compact Functions
// const sum = (a,b) => {
//     console.log(a+b);
// }
// const hello = () => {console.log("Ola");}

// Implicit Return : when arrow function only returns then implicit (automatic) return
// const mul = (a,b) => (
//     a * b
// );
// const mul = (a,b) => a * b;

// Set Timeout : inbuilt Function : setTimeout(function,timeout) : (callback argument, Timeout argument)
// console.log("Hi There!");
// setTimeout( () => {
//     console.log("Apna College");
// }, 4000); // Function wait for 4 sec then prints

// console.log("Welcome to");

// Set Interval : executes multiple times not once as timeout
// let id = setInterval( () => {
//     console.log("ApnaCollege");
// },2000);
// console.log(id);

// let id2 = setInterval( () => {
//     console.log("HelloWorld");
// },3000);
// console.log(id2);
// // To stop execute this in F12 : clearInterval(id)

// "this" with Arrow Functions : Arrow Functions -> Lexical scope : parent -> call scope
const student = {
    name: "Aman",
    marks: 95,
    prop: this, // GLobal Scope
    getName : function () { // Normal Function: Object Value
        console.log(this);
        return this.name;
    },
    getMarks : () => { // Arrow func: Parent Scope : in this it is Window Object
        console.log(this);
        return this.marks;
    },
}