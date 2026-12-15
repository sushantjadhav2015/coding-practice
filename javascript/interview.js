// 1) Count duplicate values in the array.
// function findDuplicateCount() {
//   const num = [5, 3, 2, 5, 4, 1, 2, 3, 8];
//   const sortedNum = num.sort((a, b) => a - b);
//   let duplicateCount = 0;

//   for (let i = 1; i < sortedNum.length; i++) {
//     if (sortedNum[i] === sortedNum[i - 1]) {
//       duplicateCount++;
//     }
//   }

//   return duplicateCount;
// }

// console.log(findDuplicateCount());

// 2) print the console after 5 sec dont use setTimeOut direct
// function delay(ms) {
//   return new Promise((resolve, reject) => {
//     if (ms <= 0) {
//       reject(new Error("Enter a valid delay"));
//     } else {
//       setTimeout(() => {
//         resolve("Second console printed");
//       }, ms);
//     }
//   });
// }

// async function printMsg() {
//   console.log("First message");
//   await delay(5000);
//   console.log("Second message");
// }

// printMsg().catch((error) => console.error(error.message));

// 3) // Write a function which returns the number of duplicate characters in a string
// Example 1:
// Input:  ab cd ef a
// Output: 1
// Reason: only 'a' is the duplicate character
//
// Example 2:
// Input:  abbacdde
// Output: 3
// Reason: 'a', 'b', and 'd' are the duplicate characters

// function getCountOfDuplicateCharacters(inputStr) {
//     // Write your logic here

//     let obj = {};
//     let duplicate = 0;
//     for(let i=0; i<inputStr.length; i++){
//         if(inputStr[i] == " "){
//             continue;
//         }

//         if(!obj[inputStr[i]]){
//           obj[inputStr[i]] = 1;
//         }else{
//             obj[inputStr[i]] += 1;
//         }
//     }

//     for(const c in obj){
//         // console.log("Chares", obj[c]);
//         if(obj[c] > 1){
//             duplicate +=1;
//         };
        
//     }
//     // console.log("Obj :-", obj);
//     return duplicate;
// }

// // Test cases
// console.log("Output 1:", getCountOfDuplicateCharacters("ab cd ef a"));
// console.log("Output 2:", getCountOfDuplicateCharacters("abbacdde"));