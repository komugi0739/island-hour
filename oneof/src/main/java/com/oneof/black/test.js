let deck = [];
let hand = [];

function reload(){
    let suits ["♤", "♡", "♧", "♢"];
    let max = 13;
    for(let suit of suits){
        for(let i=1; i<=max; i++){
            deck.push(`${suit}${i}`);
        }
    }
}
