#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT
javac -Xlint:all -d "$build_dir" first50/01_arrays_and_hashing/*.java tests/OptimizationChecks.java
java -cp "$build_dir" OptimizationChecks
