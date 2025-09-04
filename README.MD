# SortedLinkedList implementations
This repository contains two implementations of a `SortedLinkedList`:

## 1. Generic
- Based on generic type parameter: `T extends Comparable<T>`.
- Enforces that all added elements must belong to the same class as the first inserted element.
- Allows any comparable type, not limited to integers or strings.

## 2. Sealed
- Uses a `sealed interface` with only two permitted types: `AllowedInt` and `AllowedString`.
- Restricts usage to these specific types only (based on our custom implementations).
- Ensures type safety at compile time via sealed type hierarchy.

## 3. Tests
- No external libraries used, so tests execute in two separate `main` methods.
- All public methods for both implementations are covered in the `test` package.
- Includes tests for:
    - `add`
    - `remove`
    - `getByIndex`
    - `getFirst` / `getLast`
    - `contains`
    - `clear`
    - `size`
    - `iterator`
    - `type enforcement`