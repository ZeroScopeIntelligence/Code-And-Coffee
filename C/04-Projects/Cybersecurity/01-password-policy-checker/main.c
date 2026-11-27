#include <stdio.h>
#include <string.h>
#include <ctype.h>

static void evaluate_sample(const char *sample) {
    /* TODO: Track length, uppercase, lowercase, digit, and symbol rules. */
    /* TODO: Print which policy rules this fictional sample meets. */
    (void)sample;
}

int main(void) {
    /* Fictional test data only. Do not replace these with real passwords. */
    const char *samples[] = {
        "short7!",
        "Example-Only-42!",
        "alllowercaseexample"
    };
    const size_t count = sizeof(samples) / sizeof(samples[0]);

    for (size_t i = 0; i < count; i++) {
        evaluate_sample(samples[i]);
    }

    return 0;
}
