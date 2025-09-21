var x = 10;

function f() {
    console.log("Valor de x em f(): " + x);
}

function g() {
    var x = 20;  
    console.log("Valor de x local em g(): " + x);
    f();  
}

console.log("Valor global de x: " + x);
g();
console.log("Valor global de x após g(): " + x);