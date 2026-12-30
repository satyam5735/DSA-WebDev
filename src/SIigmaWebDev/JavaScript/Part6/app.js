// // Topic: Functions
// function hello() {
//     console.log("HELLO")
// }
// hello();
// // hello();
// // hello();

// function printName() {
//     console.log("Apna College");
//     console.log("Sigma");
// }
// printName();

// function print1to5() {
//     for(let i=1; i<=5; i++) {
//         console.log(i);
//     }
// }
// print1to5();

// function isAdult() {
//     let age = 18;
//     if(age >= 18) {
//         console.log("Adult");
//     } else {
//         console.log("Not Adult");
//     }
// }
// isAdult();


// function DiceProb() {
//     let rand = Math.floor(Math.random() * 6) + 1;
//     console.log(rand);
// }
// DiceProb();

// // Topic: Functions with arguments
// function PrintInfo(name, age) {
//     console.log(`${name}'s age is ${age}.`);
// }
// PrintInfo("Shraddha", 23);
// PrintInfo("Rajat", 19);
// PrintInfo("Karan");
// PrintInfo("14");

// function sum(a,b) {
//     console.log(a+b);
// }
// sum(3,4)
// sum(21,39)


// // Practice Q4 -> Table
// function printTable(n) {
//     for(let i=n; i<=n*10; i+=n) {
//         console.log(i);
//     }
// }
// printTable(2);

// Return Function
// function sum(a,b) {
//     return a+b;
//     console.log(sum(2,3)); // Statements after return will not get executed
// }
// let s = sum(3,4); // To Lock and print Values
// console.log(s);
// console.log(sum(sum(3,2),3));

// Practice Q5 : sum from 1 to n : variable and function name must be different
// function sum(n) {
//     let total = 0;
//     for (let i=1;i<=n;i++){
//         total = total + i;
//     }
//     return total; // Always return inside the function
// }

// Practice Q6
// let str = ["hi","hello","ola"];

// function concat(str){
//     let result = "";

//     for(let i=0;i<str.length;i++) {
//         result += str[i];
//     }
//     return result;
// }


// Lexical Scope : Outer variales can be used by inner function : Opposite is not True
// function outerFunc() {
//     let x = 5;
//     let y = 6;
//     function innerFunc() {
//         console.log(x);
//     }
//     innerFunc();

//     // function innerFunc() {
//     //     console.log(x);
//     // }
//     // let x = 5;
//     // let y = 6;

//     // innerFunc();   : before defining variables. function can be called: concept Hoisting
// }

// Practice Q7
// let greet = "hello";
// function changeGreet() {
//     let greet = "namaste";
//     console.log(greet);
//     function innerGreet() {
//         console.log(greet);
//     }
// }
// console.log(greet);
// changeGreet();

// Function Expressions
// let name = "shraddha";

// let sum = function(a,b) {
//     return a+b;
// } // : sum(3,2)

// High order Function arguments
// function multipleGreet(func,count) {
//     for (let i=1;i<=count;i++) {
//         func();
//     }
// }
// let greet = function() {
//     console.log("hello");
// }
// // multipleGreet(greet,10);
// multipleGreet(function() {console.log('namaste')},1000);

// High order Function Returns
// function oddEvenTest(request) {
//     if (request == "odd") {
//         return function(n) {
//             console.log(!(n%2==0));
//         }
//     }
//     if (request == "even") {
//         return function(n) {
//             console.log((n%2==0));
//         }
//     }
//     else {
//         console.log("Wrong Request");
//     }
// }
// let request = "odd";
// // Output :
// // request
// // 'odd'
// // let func = oddEvenTest(request)
// // undefined
// // func
// // ƒ (n) {
// //             console.log(!(n%2==0));
// //         }
// // func(10)
// // app.js:147 false

// Methods
const calculator = {
    num: 55,
    add : function(a,b) {
        return a+b;
    },
    sub : function(a,b) {
        return a-b;
    },
    mul : function(a,b) {
        return a*b;
    },
}