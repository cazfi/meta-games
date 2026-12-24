/* SPDX-License-Identifier: MIT */
/* Runs imagequant-sys/c_test/test.c, which upstream starts from "cargo test" */
#include <stdio.h>

void run_liq_tests(void);

int main(void)
{
	run_liq_tests();
	puts("PASS: c_test");
	return 0;
}
