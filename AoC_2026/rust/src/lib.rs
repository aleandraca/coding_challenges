use std::fs;

pub fn read_input(day: &str, filename: &str) -> String {
    let path = format!("../inputs/{day}/{filename}");
    fs::read_to_string(&path)
        .unwrap_or_else(|e| panic!("Failed to read input file: {path}, Error: {e}"))
}