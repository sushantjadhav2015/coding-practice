// 1) Revers stirng
// function reverseString(str) {
//   let reverseString = "";

//   for (let i = str.length - 1; i >= 0; i--) {
//     reverseString += str[i];
//   }
//   return reverseString;
// }

// console.log(reverseString("hello"));

// 2) Count the frequency of each character in a string (excluding spaces)
// function countFrequency(){
//   const str = "sushant jadhav"
//   let charCount = {};
//   for(let i = 0; i < str.length; i++) {
//     if (str[i] === " ") continue; // Skip spaces
//     const char = str[i];
//     charCount[char] = (charCount[char] || 0) + 1;
//   }
//   return charCount;
// }

// console.log(countFrequency());

// 3) Get the unique number form the given array
// function uniqueNum(){
//   const arr = [1, 2, 3, 4, 5, 4, 8, 2, 3, 8, 7, 2, 5,6]

//   const uniqueArr = [...new Set(arr)]
//   console.log(uniqueArr)
// }

// uniqueNum()

// 4) Partetion numbers in event and odd
// function evenAndOddNum() {
//   const arr = [1, 2, 3, 4, 5, 4, 8, 2, 3, 8, 7, 2, 5, 6];
//   const even = [];
//   const odd = [];

//   for (const num of arr) {
//     if (num % 2 == 0) {
//       even.push(num);
//     } else {
//       odd.push(num);
//     }
//   }
//   console.log("even :", even, "Odd :", odd);
// }

// evenAndOddNum();

// 5) Find the length of each word
// function findLength() {
//   const arr = ["apple", "banana", "cherry", "date"];
//   const countObj = {};
//   for (const word of arr) {
//     countObj[word] = word.length;
//   }
//   return countObj;
// }

// console.log("counted -", findLength());
