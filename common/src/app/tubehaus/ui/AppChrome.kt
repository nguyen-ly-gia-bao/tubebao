package app.tubehaus.ui

import app.tubehaus.engine.YouTube
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.zIndex
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** TubeBao cat logo */
@Composable
fun HouseMark(modifier: Modifier = Modifier) {
    val bytes = remember { java.util.Base64.getDecoder().decode(CAT_LOGO_B64) }
    coil3.compose.AsyncImage(bytes, "TubeBao", modifier.clip(Round(8.dp)), contentScale = androidx.compose.ui.layout.ContentScale.Crop)
}
private const val CAT_LOGO_B64 = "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"

/** shown once per start of the app (not again when the language or the TV look rebuilds the page) */
private var introDone = false

/**
 * The opening, like a film studio's: the house drops in big in the middle with a glow behind it, then
 * moves aside as the name slides out from behind it letter by letter, holds a beat, and the whole mark
 * rushes toward you and fades into the page (already loading underneath). About a second and a half.
 */
@Composable
internal fun OpeningIntro(app: AppState) {
    // Settings → Display → Opening animation, off: the page at once (it is ready under the animation anyway)
    if (introDone || app.store.settings.value.noIntro) return
    val word = "TubeBao"
    val mark = remember { Animatable(0f) }
    val slide = remember { Animatable(0f) }
    val letters = remember { List(word.length) { Animatable(0f) } }
    val glow = remember { Animatable(0f) }
    val zoom = remember { Animatable(0f) }
    var gone by remember { mutableStateOf(false) }
    var wordW by remember { mutableStateOf(0f) }
    LaunchedEffect(Unit) {
        if (app.platform.weak) {
            // a small TV stick: everything at once and a short fade
            mark.snapTo(1f); slide.snapTo(1f); letters.forEach { it.snapTo(1f) }
            delay(400); zoom.animateTo(1f, tween(250))
        } else {
            launch { glow.animateTo(1f, tween(700, easing = Motion.out)) }
            mark.animateTo(1f, spring(dampingRatio = 0.5f, stiffness = 260f))
            // the house steps aside while the letters come out from behind it, one after another
            launch { slide.animateTo(1f, tween(520, easing = Motion.emphasizedIn)) }
            letters.forEachIndexed { i, a ->
                launch { delay(i * 45L); a.animateTo(1f, spring(dampingRatio = 0.62f, stiffness = 420f)) }
            }
            delay(word.length * 45L + 520)
            zoom.animateTo(1f, tween(480, easing = androidx.compose.animation.core.CubicBezierEasing(0.55f, 0f, 0.9f, 0.4f)))
        }
        introDone = true
        gone = true
    }
    if (gone) return
    val c = MaterialTheme.colorScheme
    val accent = Color(0xFFFF8C32)
    Box(
        Modifier.fillMaxSize().graphicsLayer { alpha = (1f - zoom.value * 1.25f).coerceIn(0f, 1f) }.background(c.background)
            // nothing under it takes a tap while it shows
            .pointerInput(Unit) { awaitPointerEventScope { while (true) awaitPointerEvent().changes.forEach { it.consume() } } },
        contentAlignment = Alignment.Center,
    ) {
        // the soft light behind the mark, swelling as it lands
        Box(Modifier.size(320.dp).graphicsLayer { val k = 0.5f + 0.7f * glow.value + 2.5f * zoom.value; scaleX = k; scaleY = k; alpha = glow.value * 0.55f }
            .background(Brush.radialGradient(listOf(accent.copy(alpha = 0.35f), Color.Transparent))))
        Row(
            Modifier.graphicsLayer {
                // centred on the house alone at first, on the whole name once it is out; then the rush forward
                translationX = (1f - slide.value) * wordW / 2
                val k = 1f + 5f * zoom.value * zoom.value
                scaleX = k; scaleY = k
            },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            HouseMark(Modifier.zIndex(1f).size(width = 64.dp, height = 54.dp).graphicsLayer {
                val k = 2.2f - 1.2f * mark.value; scaleX = k; scaleY = k; alpha = mark.value.coerceIn(0f, 1f)
            })
            Row(Modifier.padding(start = 12.dp).onSizeChanged { wordW = it.width.toFloat() }) {
                word.forEachIndexed { i, ch ->
                    val a = letters[i]
                    Text(ch.toString(), Modifier.graphicsLayer {
                        alpha = a.value.coerceIn(0f, 1f)
                        // each letter slides out from the house's side
                        translationX = -(i + 1) * 18.dp.toPx() * (1f - a.value)
                    }, fontWeight = FontWeight.ExtraBold, fontSize = 40.sp, letterSpacing = (-1.4).sp, color = c.onBackground)
                }
            }
        }
    }
}

@Composable
fun Logo(modifier: Modifier = Modifier, app: AppState? = null) {
    // connected to a server with a name and picture of its own: those, as on its website (#753)
    val set = app?.store?.settings?.state?.collectAsState()?.value?.takeIf { it.server.isNotEmpty() }
    val name = "TubeBao" // TubeBao branding stays even when a server is connected
    val logo = "" // keep the TubeBao cat mark; a server logo never replaces it
    // (one that can't be loaded or drawn leaves the house in its place)
    var failed by remember(logo) { mutableStateOf(false) }
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        if (logo.isNotEmpty() && !failed) coil3.compose.AsyncImage(logo, null, Modifier.height(26.dp).widthIn(min = 22.dp, max = 90.dp),
            onError = { failed = true }, contentScale = androidx.compose.ui.layout.ContentScale.Fit)
        else {
        // the computer: the house on its dark rounded square, as the app's icon in the taskbar and on the .exe
        val p = LocalPlatform.current
        if (!p.touch && !p.tv) Box(Modifier.size(28.dp).clip(Round(6.5.dp)).background(Color(0xFF14283F)), contentAlignment = Alignment.Center) {
            HouseMark(Modifier.fillMaxSize().padding(4.dp))
        }
        else HouseMark(Modifier.size(width = 26.dp, height = 22.dp))
        }
        Spacer(Modifier.width(6.dp))
        Text("TubeBao", Modifier.widthIn(max = 200.dp), fontWeight = FontWeight.ExtraBold, fontSize = 19.sp, letterSpacing = (-0.6).sp,
            maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
    }
}

@Composable
// page, depth: the page shown and how deep it is, without the watch sheet over it (so the bar under
// the sheet is already what it will be when the video folds away)
internal fun TopBar(app: AppState, onMenu: (() -> Unit)? = null, page: Screen = app.current, depth: Int = app.stack.size, tabs: Boolean = true) {
    // the settings read as state, so the bar is drawn again when one changes: the logo and the bell switched in
    // Settings show at once (a plain read of them waited for something else to redraw the bar)
    val set = app.store.settings.state.collectAsState().value
    val incognito = app.store.incognito.collectAsState().value
    Column {
        Row(Modifier.fillMaxWidth().height(52.dp).padding(start = 14.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            if (onMenu != null) IconButton(onClick = onMenu) { Icon(Sym.Menu.fill, tr("Menu")) }
            // on a computer too: a touchpad has no side buttons, and Alt+arrows aren't known to everyone (#442, #502)
            if (depth > 1) {
                IconButton(onClick = { app.back() }) { Icon(Sym.ArrowBack.fill, tr("Back")) }
            }
            if (!set.hideLogo) Logo(Modifier.clickable { app.go(Screen.Home) }, app)
            // a computer: a search box in the middle of the bar, as on YouTube's website (a click opens search)
            if (!LocalCompact.current && !app.platform.touch && !app.platform.tv) {
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    DeskSearchBox(app, Modifier.widthIn(max = 640.dp).fillMaxWidth().padding(horizontal = 24.dp))
                }
            } else {
                Spacer(Modifier.weight(1f))
                if (app.bellShown()) NotifBell(app)
                IconButton(onClick = { app.go(Screen.Search()) }) { Icon(Sym.Search.outline, tr("Search")) }
            }
            // incognito on (#416): said in the bar on every page, a tap switches it off
            if (incognito) IconButton(onClick = { app.store.incognito.value = false; app.toast(tr("Incognito off")) }) {
                Icon(Sym.Incognito.fill, tr("Turn off incognito"), tint = MaterialTheme.colorScheme.primary)
            }
            // a computer: the bell beside the search box, as on YouTube's website
            if (!LocalCompact.current && !app.platform.touch && !app.platform.tv && app.bellShown()) NotifBell(app)
            // the person using it, with a quick switch to someone else (a TV asks who's watching instead)
            // a phone: only once there is someone to switch to (#437: an account each, a tap apart)
            if (!app.platform.tv && (!LocalCompact.current || app.store.people.state.collectAsState().value.names.size > 1)) PersonButton(app)
            if (LocalCompact.current || (onMenu != null && app.store.settings.value.railCollapsed && !app.desk)) IconButton(onClick = { app.go(Screen.Settings) }) { Icon(Sym.Settings.outline, tr("Settings")) }
        }
        // every device: Home, Subscriptions, Music, Live and More under the logo, on those pages themselves
        // with the side menu they sit beside it instead, over the page (Shell); a phone's Subscriptions is a bottom tab of its own
        if (tabs && depth == 1 && page.underHome() && !(LocalCompact.current && page == Screen.Subs)) TopTabs(app)
    }
}
