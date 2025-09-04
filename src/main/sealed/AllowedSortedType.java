package main.sealed;

public sealed interface AllowedSortedType
        extends Comparable<AllowedSortedType>
        permits AllowedInt, AllowedString {
}
