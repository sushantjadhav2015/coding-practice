// // 1) Find the second-largest number
// function findSecondLargestNumber() {
//   const numbers = [10, 5, 20, 8, 20, 15, 10, 25];

//   let largest = -Infinity;
//   let secondLargest = -Infinity;

//   for (let i = 0; i < numbers.length; i++) {
//     if (numbers[i] > largest) {
//       secondLargest = largest;
//       largest = numbers[i];
//     } else if (numbers[i] < largest && numbers[i] > secondLargest) {
//       secondLargest = numbers[i];
//     }
//   }

//   return secondLargest === -Infinity ? null : secondLargest;
// }

// console.log(findSecondLargestNumber());

// // 2) Remove duplicate elements from an array
// function removeDuplicateEle() {
//   const numbers = [10, 20, 10, 30, 40, 20, 50, 30];

//   let obj = {};
//   let uniqueArray = [];

//   for (const num of numbers) {
//     if (!obj[num]) {
//       obj[num] = 1;
//       uniqueArray.push(num);
//     } else {
//       obj[num] += 1;
//     }
//   }
//   return uniqueArray;
// }

// console.log(removeDuplicateEle());

// // 3) Find duplicate elements and their frequency
// function duplicateEleFrequency() {
//   const numbers = [10, 20, 10, 30, 40, 20, 50, 30, 10, 60, 20];

//   const obj = {};

//   for (const num of numbers) {
//     if (!obj[num]) {
//       obj[num] = 1;
//     } else {
//       obj[num] += 1;
//     }
//   }
//   return obj;
// }

// console.log(duplicateEleFrequency());

// // 4) Group employees by department
// function groupByDepartment() {
//   const employees = [
//     { id: 1, name: "Rahul", department: "IT" },
//     { id: 2, name: "Priya", department: "HR" },
//     { id: 3, name: "Amit", department: "IT" },
//     { id: 4, name: "Sneha", department: "Finance" },
//     { id: 5, name: "Vikram", department: "HR" },
//     { id: 6, name: "Neha", department: "IT" },
//     { id: 7, name: "Karan", department: "Finance" },
//   ];

//   let groupByDept = {};

//   for (const emp of employees) {
//     if (!groupByDept[emp.department]) {
//       groupByDept[emp.department] = [emp];
//     } else {
//       groupByDept[emp.department].push(emp);
//     }
//   }

//   return groupByDept;
// }

// console.log(groupByDepartment());

// // 5) Flatten a nested array
// function flattenArray() {
//   const numbers = [1, [2, 3], [4, [5, 6]], 7, [8, [9, [10]]]];

//   const flatArray = [];
//   const recursive = (arr) => {
//     for (const item of arr) {
//       if (Array.isArray(item)) {
//         recursive(item);
//       } else {
//         flatArray.push(item);
//       }
//     }
//   };
//   recursive(numbers);
//   return flatArray;
// }

// console.log(flattenArray());

// // 6 – Find the missing number
// function findMissingNum() {
//   const numbers = [1, 2, 4, 5, 6, 7, 8, 9, 10];

//   const n = numbers.length + 1;
//   const expectedSum = (n * (n + 1)) / 2;

//   let actualSum = 0;

//   for (const num of numbers) {
//     actualSum += num;
//   }

//   return expectedSum - actualSum;
// }

// console.log(findMissingNum());

// // 7 – Two Sum Problem find target and return the index of that 2 numbers
// function twoSum() {
//   const numbers = [11, 15, 3, 6, 2, 7];
//   const target = 9;

//   const obj = {};

//   for (let i = 0; i < numbers.length; i++) {
//     const complement = target - numbers[i];

//     console.log("obj", obj)
//     if (obj[complement] !== undefined) {
//       return [obj[complement], i];
//     }

//     obj[numbers[i]] = i;
//   }

//   return [];
// }

// console.log(twoSum());

// 8 – Sort an array of objects
// Problem statement: You receive employee records from an API. Sort employees based on their salary in descending order (highest to lowest).
// use any methods
// function sortTheArrayWithSalary() {
//   const employees = [
//     { id: 1, name: "Rahul", salary: 45000 },
//     { id: 2, name: "Priya", salary: 65000 },
//     { id: 3, name: "Amit", salary: 35000 },
//     { id: 4, name: "Sneha", salary: 85000 },
//     { id: 5, name: "Vikram", salary: 55000 },
//   ];

//   const sorted = [...employees].sort((a, b) => a.salary - b.salary);
//   return sorted;
// }
// console.log(sortTheArrayWithSalary());

// 9 – Reverse a string
// function reverseString() {
//   const str = "JavaScript";
//   let reverse = "";

//   for (let i = str.length - 1; i >= 0; i--) {
//     reverse = reverse + str[i];
//   }

//   return reverse;
// }

// console.log(reverseString());

// 10 – Find the first non-repeating character
function nonRepeatingChar() {
  const chars = "swiss";
  const obj = {};

  // First loop: Count frequency
  for (const char of chars) {
    if (!obj[char]) {
      obj[char] = 1;
    } else {
      obj[char]++;
    }
  }

  // Second loop: Find first non-repeating character
  for (const char of chars) {
    if (obj[char] === 1) {
      return char;
    }
  }

  return null;
}

console.log(nonRepeatingChar());
