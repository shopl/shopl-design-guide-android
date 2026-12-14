package com.shopl.sdg.template.rich_text.style

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography

internal const val RICH_TEXT_INPUT_HEIGHT = 200

internal fun richTextDocument(): String =
    """
    <!doctype html>
    <html>
    <head>
      <meta charset="utf-8">
      <meta name="viewport" content="width=device-width, initial-scale=1">
      <meta http-equiv="Content-Security-Policy"
            content="default-src 'none'; script-src 'self'; style-src 'unsafe-inline'; font-src 'self'">
      <style>
        @font-face { font-family: Pretendard; font-weight: 400; src: url('./regular.otf'); }
        @font-face { font-family: Pretendard; font-weight: 600; src: url('./semibold.otf'); }

        html, body { margin: 0; padding: 0; }
        body {
          --ink: ${SDGColor.Neutral700.cssColor()};
          --link: ${SDGColor.Primary300.cssColor()};
          --highlight: ${SDGColor.YellowY_a10.cssColor()};
          color: var(--ink);
          font-family: Pretendard, sans-serif;
          ${SDGTypography.Body1R.cssTypography()}
          overflow-wrap: break-word;
        }
        .tiptap {
          min-height: 100vh;
          outline: none;
          white-space: pre-wrap;
          caret-color: transparent;
        }
        .tiptap p, .tiptap h1, .tiptap h2, .tiptap h3, .tiptap ul, .tiptap ol {
          margin: 0;
        }
        .tiptap h1 { ${SDGTypography.Point1SB.cssTypography(600)} }
        .tiptap h2 { ${SDGTypography.Point2SB.cssTypography(600)} }
        .tiptap h3 { ${SDGTypography.Title1SB.cssTypography(600)} }
        .tiptap strong { font-weight: 600; }
        .tiptap mark { background-color: var(--highlight); color: inherit; }
        .tiptap a { color: var(--link); text-decoration: underline; }
        .tiptap a, .tiptap u, .tiptap s { text-decoration-skip-ink: none; }
        .tiptap ol, .tiptap ul { padding-inline-start: 24px; }
        .tiptap ul[data-type="taskList"] { list-style: none; padding: 0; }
        .tiptap li[data-type="taskItem"] { display: flex; gap: 4px; }
        .tiptap img { max-width: 100%; }
        .tiptap blockquote {
          margin: 0;
          border-inline-start: 3px solid ${SDGColor.Neutral250.cssColor()};
          padding-inline-start: ${SDGSpacing.Spacing8.value}px;
          color: ${SDGColor.Neutral500.cssColor()};
        }
        body[data-input][data-disabled] .tiptap blockquote { color: inherit; }
        body[data-input] .tiptap { min-height: ${RICH_TEXT_INPUT_HEIGHT}px; }
        body[data-input][data-disabled] {
          --ink: ${SDGColor.Neutral300.cssColor()};
          --link: var(--ink);
        }
        .tiptap > .is-editor-empty:first-child::before {
          color: ${SDGColor.Neutral350.cssColor()};
          content: attr(data-placeholder);
          float: left;
          height: 0;
          pointer-events: none;
        }
        .tiptap.ProseMirror-focused > .is-editor-empty:first-child::before,
        body[data-disabled] .tiptap > .is-editor-empty:first-child::before { content: none; }
        body[data-composing] .tiptap { caret-color: var(--ink); }
        #caret {
          display: none;
          position: fixed;
          width: 2px;
          height: 20px;
          background: var(--ink);
          pointer-events: none;
        }
        #caret[data-visible] { display: block; }
      </style>
    </head>
    <body>
      <div id="editor"></div>
      <div id="caret" aria-hidden="true"></div>
      <script src="./editor.js" defer></script>
    </body>
    </html>
    """.trimIndent()

private fun SDGTypography.cssTypography(weight: Int = 400): String =
    "font-size: ${style.fontSize.value}px; line-height: ${style.lineHeight.value}px; font-weight: $weight;"

private fun Color.cssColor(): String {
    val argb = toArgb().toUInt().toString(16).padStart(8, '0')
    return "#${argb.substring(2)}${argb.take(2)}"
}
