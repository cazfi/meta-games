/* SPDX-License-Identifier: LGPL-2.1-or-later */
#include <stdio.h>
#include "SDL.h"
#include "SDL2_Pango.h"

static int failed;

static void check(const char *name, int ok)
{
	printf("%s: %s\n", ok ? "PASS" : "FAIL", name);
	failed |= !ok;
}

/* Draw the text and count the pixels that are not background */
static int drawn(SDLPango_Context *c, int *width)
{
	SDL_Surface *s = SDLPango_CreateSurfaceDraw(c);
	int x, y, n = 0;

	if (!s)
		return -1;
	*width = s->w;
	SDL_LockSurface(s);
	for (y = 0; y < s->h; y++)
		for (x = 0; x < s->w * s->format->BytesPerPixel; x++)
			n += ((Uint8 *)s->pixels)[y * s->pitch + x] !=
			     ((Uint8 *)s->pixels)[x % s->format->BytesPerPixel];
	SDL_UnlockSurface(s);
	SDL_FreeSurface(s);
	return n;
}

int main(void)
{
	SDLPango_Context *c;
	int w1 = 0, w2 = 0;

	check("SDLPango_Init", SDLPango_Init() == 0);
	c = SDLPango_CreateContext();
	check("SDLPango_CreateContext", c != NULL);
	if (!c)
		return 1;
	SDLPango_SetDefaultColor(c, MATRIX_TRANSPARENT_BACK_WHITE_LETTER);
	SDLPango_SetText(c, "Tux", -1);
	check("draw text", drawn(c, &w1) > 0);
	SDLPango_SetMarkup(c, "<b>Tux</b> malt \xc3\xa4\xc3\xb6\xc3\xbc", -1);
	check("draw markup", drawn(c, &w2) > 0 && w2 > w1);
	SDLPango_FreeContext(c);
	return failed;
}
