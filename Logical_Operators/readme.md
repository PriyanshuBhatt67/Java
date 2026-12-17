# Java Logical Operators — Theoretical Guide

A concise reference covering Java's boolean logical operators, truth tables, operator precedence, short-circuit evaluation, De Morgan's laws, and common pitfalls.

## Table of Contents

- [1. Core Operators Overview](#1-core-operators-overview)
- [2. Complete Truth Table](#2-complete-truth-table)
- [3. Operator Precedence and Grouping](#3-operator-precedence-and-grouping)
- [4. Short-Circuit Evaluation](#4-short-circuit-evaluation)
- [5. De Morgan's Laws](#5-de-morgans-laws)
- [6. Logical Exclusive OR (XOR)](#6-logical-exclusive-or-xor)
- [7. Common Pitfalls and Best Practices](#7-common-pitfalls-and-best-practices)

---

## 1. Core Operators Overview

Java's logical operators evaluate `boolean` expressions and return a `boolean` result (`true` or `false`).

| Operator | Name | Type | Short-Circuits? | Result |
| :---: | :--- | :--- | :---: | :--- |
| `&&` | Conditional AND | Binary | Yes | `true` only if **both** operands are `true` |
| `||` | Conditional OR | Binary | Yes | `true` if **at least one** operand is `true` |
| `!` | Logical NOT | Unary | N/A | Inverts the boolean value (`true` ↔ `false`) |
| `&` | Boolean Logical AND | Binary | No | `true` only if **both** operands are `true` (evaluates both sides) |
| `|` | Boolean Logical OR | Binary | No | `true` if **at least one** operand is `true` (evaluates both sides) |
| `^` | Boolean Logical XOR | Binary | No | `true` only if the operands have **different** boolean values |

> **Note:** When applied to integer types (`int`, `long`, etc.), `&`, `|`, and `^` act as **bitwise** operators. When applied to `boolean` operands, they act as **non-short-circuit logical** operators.

---

## 2. Complete Truth Table

| `A` | `B` | `A && B` (`A & B`) | `A \|\| B` (`A \| B`) | `!A` | `A ^ B` |
| :---: | :---: | :---: | :---: | :---: | :---: |
| `true` | `true` | `true` | `true` | `false` | `false` |
| `true` | `false` | `false` | `true` | `false` | `true` |
| `false` | `true` | `false` | `true` | `true` | `true` |
| `false` | `false` | `false` | `false` | `true` | `false` |

---

## 3. Operator Precedence and Grouping

When multiple operators appear in one condition without parentheses, Java evaluates them from highest to lowest precedence:

| Priority | Operator(s) | Category | Associativity |
| :---: | :--- | :--- | :--- |
| 1 (Highest) | `()` | Parentheses (Grouping) | Inner-to-outer |
| 2 | `!` | Logical NOT | Right-to-left |
| 3 | `<`, `<=`, `>`, `>=` | Relational | Left-to-right |
| 4 | `==`, `!=` | Equality | Left-to-right |
| 5 | `&` | Non-short-circuit AND | Left-to-right |
| 6 | `^` | Logical XOR | Left-to-right |
| 7 | `|` | Non-short-circuit OR | Left-to-right |
| 8 | `&&` | Short-circuit AND | Left-to-right |
| 9 | `||` | Short-circuit OR | Left-to-right |
| 10 (Lowest) | `=`, `&=`, `|=`, `^=` | Assignment | Right-to-left |

### Key Rule: `&&` Binds Tighter Than `||`

In `A || B && C`, Java evaluates `B && C` first—meaning `A || (B && C)`, **not** `(A || B) && C`. Always use parentheses whenever mixing `&&` and `||` so intent is unmistakable.

---

## 4. Short-Circuit Evaluation

Short-circuit operators (`&&` and `||`) stop evaluating from left to right as soon as the final boolean outcome is guaranteed:

- **`false && rightOperand`** → Immediately returns `false` without evaluating `rightOperand`.
- **`true || rightOperand`** → Immediately returns `true` without evaluating `rightOperand`.

### Short-Circuit vs. Non-Short-Circuit

| Feature | `&&` / `||` (Short-Circuit) | `&` / `|` (Non-Short-Circuit) |
| :--- | :--- | :--- |
| Evaluates right side when result is already known? | No | Yes |
| Safe for null checks & divide-by-zero guards? | Yes | No |
| Typical use in application code | Standard default for conditions | Rare; only when right-side evaluation is intentionally required |

### Why Short-Circuiting Matters

1. **Null-Safety Guards:** Placing `obj != null` on the left of `&&` prevents a `NullPointerException` when calling a method on `obj` on the right (`obj != null && obj.isValid()`).
2. **Divide-by-Zero Guards:** Placing `divisor != 0` on the left of `&&` prevents an `ArithmeticException` (`divisor != 0 && (total / divisor) > 5`).
3. **Performance:** Place cheap checks (like boolean flags or integer comparisons) on the left and expensive operations (like I/O or heavy method calls) on the right.

---

## 5. De Morgan's Laws

De Morgan's laws provide formal rules for distributing `!` across compound expressions and simplifying negated logic:

| Negated Form | Equivalent Expanded Form | Plain Meaning |
| :--- | :--- | :--- |
| `!(A && B)` | `!A \|\| !B` | "Not both A and B" = "Either not A, or not B" |
| `!(A \|\| B)` | `!A && !B` | "Neither A nor B" = "Not A, and also not B" |

> **Practical Tip:** When negating an expression, invert each condition **and** flip the operator (`&&` ↔ `||`).

---

## 6. Logical Exclusive OR (XOR)

The `^` operator returns `true` only when **exactly one** of its two boolean operands is `true`:

- `true ^ false` → `true`
- `false ^ true` → `true`
- `true ^ true` → `false`
- `false ^ false` → `false`

Because the result always depends on both operands, `^` **never short-circuits**. It is useful for mutually exclusive rules (such as allowing either a promo code or a student discount, but not both).

---

## 7. Common Pitfalls and Best Practices

### Common Pitfalls

| Pitfall | Problematic Pattern | Correct Pattern | Why It Matters |
| :--- | :--- | :--- | :--- |
| Reversed guard order | `str.isEmpty() && str != null` | `str != null && str.isEmpty()` | Calling a method before checking `null` throws `NullPointerException`. |
| Using `&` instead of `&&` for guards | `n != 0 & (10 / n > 1)` | `n != 0 && (10 / n > 1)` | `&` always evaluates the right side, triggering `ArithmeticException`. |
| Unparenthesized mixed operators | `isAdmin \|\| isOwner && isActive` | `(isAdmin \|\| isOwner) && isActive` | `&&` runs before `\|\|`, which can bypass intended access checks. |
| Redundant boolean comparison | `if (isValid == true)` | `if (isValid)` | Adds noise and risks accidental assignment (`if (isValid = true)`). |
| Double negation | `if (!isNotEmpty)` | `if (isEmpty)` | Harder to read and prone to logic errors. |

### Best Practices

- **Default to `&&` and `||`** over `&` and `|` for all standard boolean logic.
- **Always parenthesize** expressions that mix `&&` and `||`.
- **Name booleans positively** (`isEnabled`, `hasAccess`, `canEdit`) rather than negatively (`isNotDisabled`).
- **Extract complex conditions** into well-named intermediate `boolean` variables or helper methods for readability.
- **Avoid side effects** (such as `++i` or mutating state) inside boolean conditions, as short-circuiting can skip them unpredictably.