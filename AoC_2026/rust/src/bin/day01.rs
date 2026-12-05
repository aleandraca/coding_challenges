use aoc_2026::read_input;
use std::collections::HashMap;
use std::cmp::Reverse;

fn part1(input: &str) -> u64 {
  let mut map = HashMap::new();
  
  for line in input.lines() {
    let id: u32 = line.parse().expect("Not a number");
    *map.entry(id).or_insert(0) += 1;
  }
  
  let mut pairs: Vec<(u32, u32)> = map.into_iter().collect();
  pairs.sort_unstable_by_key(|&(_, count)| Reverse(count));
  pairs.iter().take(3).map(|&(id, _)| id as u64).product()
}

fn part2(input: &str) -> u64 {
  let mut map = HashMap::new();
  
  for line in input.lines() {
    let id: u32 = line.parse().expect("Not a number");
    *map.entry(id).or_insert(0) += 1;
  }
  
  let mut pairs: Vec<(u32, u32)> = map.into_iter().collect();
  pairs.sort_unstable_by_key(|&(_, count)| count);
  pairs.iter().take(3).map(|&(id, _)| id as u64).product()
}

#[cfg(test)]
mod tests {
  use super::*;

  #[test]
  fn test_part1_sample() {
    let sample = read_input("day01", "sample.txt");
    assert_eq!(part1(&sample), 186276);
  }
  
  #[test]
  fn test_part1_input() {
    let input = read_input("day01", "input.txt");
    assert_eq!(part1(&input), 134626765);
  } 

  #[test]
  fn test_part2_sample() {
    let input = read_input("day01", "sample.txt");
    assert_eq!(part2(&input), 193050);
  } 

  #[test]
  fn test_part2_input() {
    let input = read_input("day01", "input.txt");
    assert_eq!(part2(&input), 220355787);
  } 
}