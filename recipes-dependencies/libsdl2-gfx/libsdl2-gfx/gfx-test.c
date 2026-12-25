/* SPDX-License-Identifier: Zlib */
#include <stdio.h>
#include <string.h>
#include "SDL.h"
#include "SDL2_gfxPrimitives.h"
#include "SDL2_imageFilter.h"
#include "SDL2_rotozoom.h"

static int failed;

static void check(const char *name, int ok)
{
	printf("%s: %s\n", ok ? "PASS" : "FAIL", name);
	failed |= !ok;
}

static Uint32 pixel(SDL_Surface *s, int x, int y)
{
	return *(Uint32 *)((Uint8 *)s->pixels + y * s->pitch + x * 4) & 0xffffff;
}

int main(void)
{
	SDL_Surface *s = SDL_CreateRGBSurfaceWithFormat(0, 64, 64, 32, SDL_PIXELFORMAT_ARGB8888);
	SDL_Renderer *r = SDL_CreateSoftwareRenderer(s);
	SDL_Surface *z;
	unsigned char a[32], b[32], sum[32];
	int i, ok = 1;

	boxRGBA(r, 0, 0, 31, 31, 255, 0, 0, 255);
	filledCircleRGBA(r, 48, 48, 8, 0, 255, 0, 255);
	SDL_RenderPresent(r);
	check("boxRGBA", pixel(s, 10, 10) == 0xff0000 && pixel(s, 40, 10) == 0);
	check("filledCircleRGBA", pixel(s, 48, 48) == 0x00ff00 && pixel(s, 60, 60) == 0);

	z = zoomSurface(s, 2.0, 2.0, SMOOTHING_OFF);
	check("zoomSurface", z && z->w == 128 && z->h == 128 && pixel(z, 20, 20) == 0xff0000);

	/* The filters have an assembly version (MMX) on x86 */
	memset(a, 200, sizeof(a));
	memset(b, 100, sizeof(b));
	check("imageFilterAdd", SDL_imageFilterAdd(a, b, sum, sizeof(sum)) == 0);
	for (i = 0; i < 32; i++)
		ok &= sum[i] == 255;
	check("imageFilterAdd saturates", ok);
	return failed;
}
