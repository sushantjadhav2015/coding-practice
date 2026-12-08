// Revers stirng
function reverseString(str) {
  const arr = str.split("");
  let reverseString = "";

  for (let i = arr.length - 1; i >= 0; i--) {
    reverseString += arr[i];
  }
  return reverseString;
}

console.log(reverseString("hello"));
