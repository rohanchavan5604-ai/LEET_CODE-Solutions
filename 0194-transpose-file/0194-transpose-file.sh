# Read from the file file.txt and print its transposed content to stdout.

awk '
{
    for (i = 1; i <= NF; i++) {
        a[i] = a[i] (a[i] == "" ? "" : " ") $i
    }
}
END {
    for (i = 1; i <= NF; i++) {
        print a[i]
    }
}' file.txt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna