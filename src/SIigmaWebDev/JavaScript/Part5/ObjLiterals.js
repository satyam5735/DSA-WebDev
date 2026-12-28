// Topic: Get Values
// const classInfo  = {
//     name: 'John',
//     age: 32,
//     marks:44
// };


// Topic: Nested Objects
// const classInfo = {
//     aman : {
//         grade: "A+",
//         city: "Delhi"
//     },
//     shraddha : {
//         grade: "A",
//         city: "Pune",
//     },
//     karan : {
//         grade: "O+",
//         city: "Mumbai",
//     },
// }


// Topic: Array Of Objects
// const classInfo = [
//     {  
//         name: "Aman",
//         grade: "A+",
//         city: "Delhi"
//     },
//     {
//         name: "Shraddha",
//         grade: "A",
//         city: "Pune",
//     },
//     {
//         name: "Karan",
//         grade: "O+",
//         city: "Mumbai",
//     },
// ]

// Topic: Random Integers
// let random = Math.floor(Math.random()*10) + 1
// random

// Topic : Gussing Game
const max = prompt("Enter the maximum number");

let randomNumber = Math.floor(Math.random() * max) + 1;
// console.log(randomNumber);
let guess = prompt("Guess the number");

while(true) {
    if(guess == "quit") {
        console.log("User Quit");
        break;
    }
    if(guess == randomNumber) {
        console.log("Congrats You are Right!, The random number is: ",randomNumber);
        break;
    } else if(guess < randomNumber) {
        guess = prompt("Guess guess is too Small, Please try again!");
    } else{
        guess = prompt("Guess guess is too Large, Please try again!");
    }

    // else{
    //     guess = prompt("Your guess was wrong. Please try again");
    // }

    // Changes made from this temporary Device
}
