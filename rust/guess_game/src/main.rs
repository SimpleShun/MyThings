use rand::Rng;
use std::io;
fn main() {
    let _random_number = rand::thread_rng().gen_range(1..=100);
    println!("Welcome to a simple game");
    println!("guess a number");
    let mut guess = String::new();

    io::stdin()
        .read_line(&mut guess)
        .expect("failed to read line");
    println!("your guess was {guess}");
}
