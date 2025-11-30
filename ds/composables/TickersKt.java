package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ReportManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Tickers.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001al\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\f2\u0006\u0010\u000e\u001a\u00020\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010\u0013\u001aX\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0081\u0001\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0002\b\f2'\b\u0002\u0010\u001c\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010!\u001aP\u0010\"\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0002\b\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010#\u001a \u0010$\u001a\u00020\t2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010&\u001a\u001d\u0010'\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010(\u001a\r\u0010)\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\r\u0010+\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\r\u0010,\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\u001d\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010(\u001a\r\u0010.\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\r\u0010/\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\r\u00100\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\u001d\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0007¢\u0006\u0002\u00102\u001a\r\u00103\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*\u001a\r\u00104\u001a\u00020\tH\u0001¢\u0006\u0002\u0010*¨\u00065"}, d2 = {"cardColors", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "Lcom/moneyfarm/ds/composables/models/CardBorder;", "Lcom/moneyfarm/ds/composables/models/CheckboxState;", "(Lcom/moneyfarm/ds/composables/models/CheckboxState;Landroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "", "(ZLandroidx/compose/runtime/Composer;I)Lkotlin/Pair;", "Ticker", "", "textContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "stateIcon", "checked", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "leadingIcon", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Checkbox", "text", "", "onClickCheckbox", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "state", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lcom/moneyfarm/ds/composables/models/CheckboxState;Landroidx/compose/runtime/Composer;II)V", "CheckboxMarkdown", "customLinkHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/ds/composables/models/CheckboxState;Landroidx/compose/runtime/Composer;II)V", "Radiobox", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/Composer;II)V", "Preview", "content", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CheckboxContent", "(Lcom/moneyfarm/ds/composables/models/CheckboxState;ZLandroidx/compose/runtime/Composer;I)V", "CheckboxFilledPreview", "(Landroidx/compose/runtime/Composer;I)V", "CheckboxPartialPreview", "CheckboxEmptyPreview", "CheckboxMarkdownContent", "CheckboxMarkdownFilledPreview", "CheckboxMarkdownPartialPreview", "CheckboxMarkdownEmptyPreview", "RadioboxContent", "(ZZLandroidx/compose/runtime/Composer;I)V", "RadioboxCheckedPreview", "RadioboxUncheckedPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TickersKt {

    /* compiled from: Tickers.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckboxState.values().length];
            try {
                iArr[CheckboxState.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckboxState.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckboxState.Filled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Checkbox$lambda$10(String str, Function0 function0, Modifier modifier, boolean z, Function2 function2, CheckboxState checkboxState, int i, int i2, Composer composer, int i3) {
        Checkbox(str, function0, modifier, z, function2, checkboxState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxContent$lambda$24(CheckboxState checkboxState, boolean z, int i, Composer composer, int i2) {
        CheckboxContent(checkboxState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxEmptyPreview$lambda$27(int i, Composer composer, int i2) {
        CheckboxEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxFilledPreview$lambda$25(int i, Composer composer, int i2) {
        CheckboxFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdown$lambda$14(String str, Function0 function0, Modifier modifier, boolean z, Function2 function2, Function1 function1, CheckboxState checkboxState, int i, int i2, Composer composer, int i3) {
        CheckboxMarkdown(str, function0, modifier, z, function2, function1, checkboxState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdownContent$lambda$30(CheckboxState checkboxState, boolean z, int i, Composer composer, int i2) {
        CheckboxMarkdownContent(checkboxState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdownEmptyPreview$lambda$33(int i, Composer composer, int i2) {
        CheckboxMarkdownEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdownFilledPreview$lambda$31(int i, Composer composer, int i2) {
        CheckboxMarkdownFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdownPartialPreview$lambda$32(int i, Composer composer, int i2) {
        CheckboxMarkdownPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxPartialPreview$lambda$26(int i, Composer composer, int i2) {
        CheckboxPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$21(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radiobox$lambda$17(String str, Function0 function0, Modifier modifier, Function2 function2, boolean z, int i, int i2, Composer composer, int i3) {
        Radiobox(str, function0, modifier, function2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioboxCheckedPreview$lambda$37(int i, Composer composer, int i2) {
        RadioboxCheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioboxContent$lambda$36(boolean z, boolean z2, int i, Composer composer, int i2) {
        RadioboxContent(z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioboxUncheckedPreview$lambda$38(int i, Composer composer, int i2) {
        RadioboxUncheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ticker$lambda$6(Function2 function2, Function2 function22, boolean z, Function0 function0, Modifier modifier, Function2 function23, int i, int i2, Composer composer, int i3) {
        Ticker(function2, function22, z, function0, modifier, function23, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Pair<Color, CardBorder> cardColors(CheckboxState checkboxState, Composer composer, int i) {
        Pair<Color, CardBorder> pair;
        Intrinsics.checkNotNullParameter(checkboxState, "<this>");
        ComposerKt.sourceInformationMarkerStart(composer, -2042601533, "C(cardColors):Tickers.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2042601533, i, -1, "com.moneyfarm.ds.composables.cardColors (Tickers.kt:29)");
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[checkboxState.ordinal()];
        if (i2 == 1) {
            composer.startReplaceGroup(-140015324);
            ComposerKt.sourceInformation(composer, "30@1329L6");
            pair = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU()), CardBorder.Default.INSTANCE);
            composer.endReplaceGroup();
        } else {
            if (i2 != 2 && i2 != 3) {
                composer.startReplaceGroup(-140016407);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-140011387);
            ComposerKt.sourceInformation(composer, "32@1450L6,32@1530L6");
            pair = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU()), new CardBorder.Custom(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.0f, 2, null));
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return pair;
    }

    public static final Pair<Color, CardBorder> cardColors(boolean z, Composer composer, int i) {
        Pair<Color, CardBorder> pair;
        ComposerKt.sourceInformationMarkerStart(composer, 515307613, "C(cardColors):Tickers.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(515307613, i, -1, "com.moneyfarm.ds.composables.cardColors (Tickers.kt:36)");
        }
        if (z) {
            composer.startReplaceGroup(1316060667);
            ComposerKt.sourceInformation(composer, "37@1664L6,37@1744L6");
            pair = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU()), new CardBorder.Custom(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.0f, 2, null));
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1316201500);
            ComposerKt.sourceInformation(composer, "39@1808L6");
            pair = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU()), CardBorder.Default.INSTANCE);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Ticker(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final boolean z, final Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function23, Composer composer, final int i, final int i2) {
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function25;
        Modifier modifier2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function26;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        ScopeUpdateScope endRestartGroup;
        int i5;
        Modifier modifier4;
        long m12398getLight0d7_KjU;
        long m12638getRegular0d7_KjU;
        CardBorder.Default r16;
        Composer startRestartGroup = composer.startRestartGroup(-2070112545);
        ComposerKt.sourceInformation(startRestartGroup, "C(Ticker)N(textContent,stateIcon,checked,onClick,modifier,leadingIcon)68@2789L970,64@2667L1092:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            function24 = function2;
            i3 = (startRestartGroup.changedInstance(function24) ? 4 : 2) | i;
        } else {
            function24 = function2;
            i3 = i;
        }
        if ((i & 48) == 0) {
            function25 = function22;
            i3 |= startRestartGroup.changedInstance(function25) ? 32 : 16;
        } else {
            function25 = function22;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                function26 = function23;
                i3 |= startRestartGroup.changedInstance(function26) ? 131072 : 65536;
                if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function27 = function26;
                } else {
                    if (i6 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i5 = i4;
                    } else {
                        i5 = i4;
                        modifier4 = modifier2;
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function28 = i5 != 0 ? null : function26;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2070112545, i3, -1, "com.moneyfarm.ds.composables.Ticker (Tickers.kt:50)");
                    }
                    if (z) {
                        startRestartGroup.startReplaceGroup(712936135);
                        ComposerKt.sourceInformation(startRestartGroup, "55@2256L6,56@2335L6,57@2429L6");
                        m12398getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getToken().getSecondary().m12399getRegular0d7_KjU();
                        m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12586getLightest0d7_KjU();
                        r16 = new CardBorder.Custom(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.0f, 2, null);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(713189994);
                        ComposerKt.sourceInformation(startRestartGroup, "59@2514L6,60@2591L6");
                        m12398getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getToken().getSecondary().m12398getLight0d7_KjU();
                        m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                        r16 = CardBorder.Default.INSTANCE;
                        startRestartGroup.endReplaceGroup();
                    }
                    final long j = m12398getLight0d7_KjU;
                    final Function2<? super Composer, ? super Integer, Unit> function29 = function24;
                    final Function2<? super Composer, ? super Integer, Unit> function210 = function25;
                    CardSimpleKt.CardSimple(modifier4, r16, CardStyle.Custom.m12300boximpl(CardStyle.Custom.m12301constructorimpl(m12638getRegular0d7_KjU)), ComposableLambdaKt.rememberComposableLambda(-502109103, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Ticker$lambda$5;
                            Ticker$lambda$5 = TickersKt.Ticker$lambda$5(Function0.this, function28, function210, j, function29, (Composer) obj, ((Integer) obj2).intValue());
                            return Ticker$lambda$5;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i3 >> 12) & 14) | 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    function27 = function28;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Ticker$lambda$6;
                            Ticker$lambda$6 = TickersKt.Ticker$lambda$6(Function2.this, function22, z, function0, modifier3, function27, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Ticker$lambda$6;
                        }
                    });
                    return;
                }
                return;
            }
            function26 = function23;
            if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        function26 = function23;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ticker$lambda$5(Function0 function0, Function2 function2, Function2 function22, long j, Function2 function23, Composer composer, int i) {
        Modifier.Companion m687clickableoSLSa3U$default;
        ComposerKt.sourceInformation(composer, "C69@2799L954:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-502109103, i, -1, "com.moneyfarm.ds.composables.Ticker.<anonymous> (Tickers.kt:69)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            if (function0 == null) {
                m687clickableoSLSa3U$default = companion;
            } else {
                m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, function0, 15, null);
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(m687clickableoSLSa3U$default, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1047348577, "C89@3545L174,96@3732L11:Tickers.kt#o4hur0");
            if (function2 == null) {
                composer.startReplaceGroup(-1047342627);
            } else {
                composer.startReplaceGroup(-1047342626);
                ComposerKt.sourceInformation(composer, "*85@3347L171");
                Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1273size3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1608402388, "C86@3414L86:Tickers.kt#o4hur0");
                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(j)), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1262913211, "C94@3692L13:Tickers.kt#o4hur0");
            function23.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            function22.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Checkbox(final String text, final Function0<Unit> onClickCheckbox, Modifier modifier, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, CheckboxState checkboxState, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i6;
        final CheckboxState checkboxState2;
        final Modifier modifier3;
        final boolean z3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClickCheckbox, "onClickCheckbox");
        Composer startRestartGroup = composer.startRestartGroup(1663858443);
        ComposerKt.sourceInformation(startRestartGroup, "C(Checkbox)N(text,onClickCheckbox,modifier,enabled,leadingIcon,state)119@4193L194,126@4409L53,118@4163L471:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClickCheckbox) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function22 = function2;
                    i3 |= startRestartGroup.changedInstance(function22) ? 16384 : 8192;
                    i6 = i2 & 32;
                    int i8 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    if (i6 == 0) {
                        if ((196608 & i) == 0) {
                            i8 = startRestartGroup.changed(checkboxState == null ? -1 : checkboxState.ordinal()) ? 131072 : 65536;
                        }
                        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            checkboxState2 = checkboxState;
                            modifier3 = modifier2;
                            z3 = z2;
                            function23 = function22;
                        } else {
                            Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                            boolean z4 = i4 != 0 ? true : z2;
                            Function2<? super Composer, ? super Integer, Unit> function24 = i5 != 0 ? null : function22;
                            final CheckboxState checkboxState3 = i6 != 0 ? CheckboxState.Empty : checkboxState;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1663858443, i3, -1, "com.moneyfarm.ds.composables.Checkbox (Tickers.kt:117)");
                            }
                            CheckboxState checkboxState4 = checkboxState3;
                            Modifier modifier4 = companion;
                            Ticker(ComposableLambdaKt.rememberComposableLambda(1902944660, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda21
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit Checkbox$lambda$7;
                                    Checkbox$lambda$7 = TickersKt.Checkbox$lambda$7(text, (Composer) obj, ((Integer) obj2).intValue());
                                    return Checkbox$lambda$7;
                                }
                            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1770620915, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit Checkbox$lambda$8;
                                    Checkbox$lambda$8 = TickersKt.Checkbox$lambda$8(CheckboxState.this, (Composer) obj, ((Integer) obj2).intValue());
                                    return Checkbox$lambda$8;
                                }
                            }, startRestartGroup, 54), checkboxState3 != CheckboxState.Empty, z4 ? onClickCheckbox : null, modifier4, function24, startRestartGroup, (57344 & (i3 << 6)) | 54 | ((i3 << 3) & 458752), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            checkboxState2 = checkboxState4;
                            z3 = z4;
                            modifier3 = modifier4;
                            function23 = function24;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit Checkbox$lambda$10;
                                    Checkbox$lambda$10 = TickersKt.Checkbox$lambda$10(text, onClickCheckbox, modifier3, z3, function23, checkboxState2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return Checkbox$lambda$10;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i3 |= i8;
                    if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                function22 = function2;
                i6 = i2 & 32;
                int i82 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                if (i6 == 0) {
                }
                i3 |= i82;
                if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function22 = function2;
            i6 = i2 & 32;
            int i822 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i6 == 0) {
            }
            i3 |= i822;
            if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function22 = function2;
        i6 = i2 & 32;
        int i8222 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i6 == 0) {
        }
        i3 |= i8222;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Checkbox$lambda$7(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@4281L6,123@4347L10,120@4207L170:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1902944660, i, -1, "com.moneyfarm.ds.composables.Checkbox.<anonymous> (Tickers.kt:120)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Checkbox$lambda$8(CheckboxState checkboxState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@4423L29:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1770620915, i, -1, "com.moneyfarm.ds.composables.Checkbox.<anonymous> (Tickers.kt:127)");
            }
            TickerCheckboxKt.TickerCheckbox(checkboxState, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CheckboxMarkdown(final String text, final Function0<Unit> onClickCheckbox, Modifier modifier, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, Function1<? super String, Boolean> function1, CheckboxState checkboxState, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i6;
        Function1<? super String, Boolean> function12;
        int i7;
        final Modifier modifier3;
        final boolean z3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final Function1<? super String, Boolean> function13;
        final CheckboxState checkboxState2;
        ScopeUpdateScope endRestartGroup;
        int i8;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClickCheckbox, "onClickCheckbox");
        Composer startRestartGroup = composer.startRestartGroup(-787038937);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxMarkdown)N(text,onClickCheckbox,modifier,enabled,leadingIcon,customLinkHandler,state)155@5136L239,163@5397L53,154@5106L516:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClickCheckbox) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function22 = function2;
                    i3 |= startRestartGroup.changedInstance(function22) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i) == 0) {
                        function12 = function1;
                        i3 |= startRestartGroup.changedInstance(function12) ? 131072 : 65536;
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changed(checkboxState == null ? -1 : checkboxState.ordinal()) ? 1048576 : 524288;
                        }
                        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            z3 = z2;
                            function23 = function22;
                            function13 = function12;
                            checkboxState2 = checkboxState;
                        } else {
                            if (i9 != 0) {
                                modifier4 = Modifier.INSTANCE;
                                i8 = i7;
                            } else {
                                i8 = i7;
                                modifier4 = modifier2;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function24 = i5 != 0 ? null : function22;
                            final Function1<? super String, Boolean> function14 = i6 != 0 ? null : function12;
                            final CheckboxState checkboxState3 = i8 != 0 ? CheckboxState.Empty : checkboxState;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-787038937, i3, -1, "com.moneyfarm.ds.composables.CheckboxMarkdown (Tickers.kt:153)");
                            }
                            Ticker(ComposableLambdaKt.rememberComposableLambda(-745621648, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit CheckboxMarkdown$lambda$11;
                                    CheckboxMarkdown$lambda$11 = TickersKt.CheckboxMarkdown$lambda$11(text, function14, (Composer) obj, ((Integer) obj2).intValue());
                                    return CheckboxMarkdown$lambda$11;
                                }
                            }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-491232241, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit CheckboxMarkdown$lambda$12;
                                    CheckboxMarkdown$lambda$12 = TickersKt.CheckboxMarkdown$lambda$12(CheckboxState.this, (Composer) obj, ((Integer) obj2).intValue());
                                    return CheckboxMarkdown$lambda$12;
                                }
                            }, startRestartGroup, 54), checkboxState3 != CheckboxState.Empty, z2 ? onClickCheckbox : null, modifier4, function24, startRestartGroup, (57344 & (i3 << 6)) | 54 | ((i3 << 3) & 458752), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function13 = function14;
                            z3 = z2;
                            modifier3 = modifier4;
                            function23 = function24;
                            checkboxState2 = checkboxState3;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit CheckboxMarkdown$lambda$14;
                                    CheckboxMarkdown$lambda$14 = TickersKt.CheckboxMarkdown$lambda$14(text, onClickCheckbox, modifier3, z3, function23, function13, checkboxState2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return CheckboxMarkdown$lambda$14;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function12 = function1;
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                function22 = function2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                function12 = function1;
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function22 = function2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            function12 = function1;
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function22 = function2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        function12 = function1;
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdown$lambda$11(String str, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C156@5150L215:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745621648, i, -1, "com.moneyfarm.ds.composables.CheckboxMarkdown.<anonymous> (Tickers.kt:156)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, null, function1, R.style.Body2, R.color.TextParagraphRegular, 0, 0, composer, 0, 98);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckboxMarkdown$lambda$12(CheckboxState checkboxState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C164@5411L29:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491232241, i, -1, "com.moneyfarm.ds.composables.CheckboxMarkdown.<anonymous> (Tickers.kt:164)");
            }
            TickerCheckboxKt.TickerCheckbox(checkboxState, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Radiobox(final String text, final Function0<Unit> function0, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i5;
        final boolean z2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(141607926);
        ComposerKt.sourceInformation(startRestartGroup, "C(Radiobox)N(text,onClick,modifier,leadingIcon,checked)184@5976L194,191@6192L54,183@5946L424:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function22 = function2;
                i3 |= startRestartGroup.changedInstance(function22) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    z2 = z;
                    i3 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                    if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                        startRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        function23 = function22;
                    } else {
                        Modifier modifier4 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                        Function2<? super Composer, ? super Integer, Unit> function24 = i4 != 0 ? null : function22;
                        if (i5 != 0) {
                            z2 = false;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(141607926, i3, -1, "com.moneyfarm.ds.composables.Radiobox (Tickers.kt:182)");
                        }
                        int i7 = ((i3 >> 6) & 896) | 54;
                        int i8 = i3 << 6;
                        Ticker(ComposableLambdaKt.rememberComposableLambda(1566319167, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Radiobox$lambda$15;
                                Radiobox$lambda$15 = TickersKt.Radiobox$lambda$15(text, (Composer) obj, ((Integer) obj2).intValue());
                                return Radiobox$lambda$15;
                            }
                        }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1389884706, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Radiobox$lambda$16;
                                Radiobox$lambda$16 = TickersKt.Radiobox$lambda$16(z2, (Composer) obj, ((Integer) obj2).intValue());
                                return Radiobox$lambda$16;
                            }
                        }, startRestartGroup, 54), z2, function0, modifier4, function24, startRestartGroup, i7 | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        function23 = function24;
                    }
                    final boolean z3 = z2;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit Radiobox$lambda$17;
                                Radiobox$lambda$17 = TickersKt.Radiobox$lambda$17(text, function0, modifier3, function23, z3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return Radiobox$lambda$17;
                            }
                        });
                        return;
                    }
                    return;
                }
                z2 = z;
                if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                }
                final boolean z32 = z2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function22 = function2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z2 = z;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
            }
            final boolean z322 = z2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function22 = function2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z2 = z;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        final boolean z3222 = z2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radiobox$lambda$15(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C187@6064L6,188@6130L10,185@5990L170:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1566319167, i, -1, "com.moneyfarm.ds.composables.Radiobox.<anonymous> (Tickers.kt:185)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Radiobox$lambda$16(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C192@6206L30:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1389884706, i, -1, "com.moneyfarm.ds.composables.Radiobox.<anonymous> (Tickers.kt:192)");
            }
            TickerRadioKt.TickerRadio(z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(2024399036);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)203@6460L140,203@6445L155:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2024399036, i2, -1, "com.moneyfarm.ds.composables.Preview (Tickers.kt:202)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1899222848, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$20;
                    Preview$lambda$20 = TickersKt.Preview$lambda$20(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$20;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$21;
                    Preview$lambda$21 = TickersKt.Preview$lambda$21(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$20(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C204@6478L116,204@6470L124:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1899222848, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (Tickers.kt:204)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-755888388, true, new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$20$lambda$19;
                    Preview$lambda$20$lambda$19 = TickersKt.Preview$lambda$20$lambda$19(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$20$lambda$19;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$20$lambda$19(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C205@6492L92:Tickers.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-755888388, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (Tickers.kt:205)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1616650596, "C206@6561L9:Tickers.kt#o4hur0");
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void CheckboxContent(CheckboxState state, final boolean z, Composer composer, final int i) {
        int i2;
        final CheckboxState checkboxState;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1872677495);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxContent)N(state,leadingIcon)228@7051L3,225@6948L135:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            checkboxState = state;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1872677495, i2, -1, "com.moneyfarm.ds.composables.CheckboxContent (Tickers.kt:214)");
            }
            Function2<Composer, Integer, Unit> lambda$749384139$designSystem_playStoreRelease = z ? ComposableSingletons$TickersKt.INSTANCE.getLambda$749384139$designSystem_playStoreRelease() : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -51761364, "CC(remember):Tickers.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            checkboxState = state;
            Checkbox("Checkbox text", (Function0) rememberedValue, null, false, lambda$749384139$designSystem_playStoreRelease, checkboxState, startRestartGroup, ((i2 << 15) & 458752) | 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxContent$lambda$24;
                    CheckboxContent$lambda$24 = TickersKt.CheckboxContent$lambda$24(CheckboxState.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxContent$lambda$24;
                }
            });
        }
    }

    public static final void CheckboxFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-497430510);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxFilledPreview)237@7226L68:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497430510, i, -1, "com.moneyfarm.ds.composables.CheckboxFilledPreview (Tickers.kt:236)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.getLambda$1996858645$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxFilledPreview$lambda$25;
                    CheckboxFilledPreview$lambda$25 = TickersKt.CheckboxFilledPreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxFilledPreview$lambda$25;
                }
            });
        }
    }

    public static final void CheckboxPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1415967215);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxPartialPreview)246@7438L69:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1415967215, i, -1, "com.moneyfarm.ds.composables.CheckboxPartialPreview (Tickers.kt:245)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.getLambda$1429519692$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxPartialPreview$lambda$26;
                    CheckboxPartialPreview$lambda$26 = TickersKt.CheckboxPartialPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxPartialPreview$lambda$26;
                }
            });
        }
    }

    public static final void CheckboxEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-678754181);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxEmptyPreview)255@7649L67:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678754181, i, -1, "com.moneyfarm.ds.composables.CheckboxEmptyPreview (Tickers.kt:254)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.m11924getLambda$44103912$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxEmptyPreview$lambda$27;
                    CheckboxEmptyPreview$lambda$27 = TickersKt.CheckboxEmptyPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxEmptyPreview$lambda$27;
                }
            });
        }
    }

    public static final void CheckboxMarkdownContent(CheckboxState state, final boolean z, Composer composer, final int i) {
        int i2;
        final CheckboxState checkboxState;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-494379750);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxMarkdownContent)N(state,leadingIcon)276@8441L3,273@8072L436:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            checkboxState = state;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-494379750, i2, -1, "com.moneyfarm.ds.composables.CheckboxMarkdownContent (Tickers.kt:262)");
            }
            Function2<Composer, Integer, Unit> m11923getLambda$2059765924$designSystem_playStoreRelease = z ? ComposableSingletons$TickersKt.INSTANCE.m11923getLambda$2059765924$designSystem_playStoreRelease() : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1642453181, "CC(remember):Tickers.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            checkboxState = state;
            CheckboxMarkdown("I authorise Moneyfarm to transfer the balance of pension(s). I understand the decision to transfer is own and I have read, understood and agreed to the [Important Considerations](https://www.moneyfarm.com/uk/key-considerations/) and [Privacy Policy](https://www.moneyfarm.com/uk/privacy/).", (Function0) rememberedValue, null, false, m11923getLambda$2059765924$designSystem_playStoreRelease, null, checkboxState, startRestartGroup, ((i2 << 18) & 3670016) | 48, 44);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxMarkdownContent$lambda$30;
                    CheckboxMarkdownContent$lambda$30 = TickersKt.CheckboxMarkdownContent$lambda$30(CheckboxState.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxMarkdownContent$lambda$30;
                }
            });
        }
    }

    public static final void CheckboxMarkdownFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(616863905);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxMarkdownFilledPreview)286@8659L76:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(616863905, i, -1, "com.moneyfarm.ds.composables.CheckboxMarkdownFilledPreview (Tickers.kt:285)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.m11922getLambda$1952925020$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxMarkdownFilledPreview$lambda$31;
                    CheckboxMarkdownFilledPreview$lambda$31 = TickersKt.CheckboxMarkdownFilledPreview$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxMarkdownFilledPreview$lambda$31;
                }
            });
        }
    }

    public static final void CheckboxMarkdownPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1599355712);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxMarkdownPartialPreview)295@8887L77:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1599355712, i, -1, "com.moneyfarm.ds.composables.CheckboxMarkdownPartialPreview (Tickers.kt:294)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.m11927getLambda$754689635$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxMarkdownPartialPreview$lambda$32;
                    CheckboxMarkdownPartialPreview$lambda$32 = TickersKt.CheckboxMarkdownPartialPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxMarkdownPartialPreview$lambda$32;
                }
            });
        }
    }

    public static final void CheckboxMarkdownEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-781356532);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckboxMarkdownEmptyPreview)304@9114L75:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-781356532, i, -1, "com.moneyfarm.ds.composables.CheckboxMarkdownEmptyPreview (Tickers.kt:303)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.getLambda$1213957033$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckboxMarkdownEmptyPreview$lambda$33;
                    CheckboxMarkdownEmptyPreview$lambda$33 = TickersKt.CheckboxMarkdownEmptyPreview$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckboxMarkdownEmptyPreview$lambda$33;
                }
            });
        }
    }

    public static final void RadioboxContent(boolean z, final boolean z2, Composer composer, final int i) {
        int i2;
        final boolean z3;
        Composer startRestartGroup = composer.startRestartGroup(-611465578);
        ComposerKt.sourceInformation(startRestartGroup, "C(RadioboxContent)N(checked,leadingIcon)324@9593L3,322@9533L131:Tickers.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            z3 = z;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-611465578, i2, -1, "com.moneyfarm.ds.composables.RadioboxContent (Tickers.kt:311)");
            }
            Function2<Composer, Integer, Unit> m11926getLambda$625861544$designSystem_playStoreRelease = z2 ? ComposableSingletons$TickersKt.INSTANCE.m11926getLambda$625861544$designSystem_playStoreRelease() : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 792111897, "CC(remember):Tickers.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            z3 = z;
            Radiobox("Radiobox text", (Function0) rememberedValue, null, m11926getLambda$625861544$designSystem_playStoreRelease, z3, startRestartGroup, ((i2 << 12) & 57344) | 54, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RadioboxContent$lambda$36;
                    RadioboxContent$lambda$36 = TickersKt.RadioboxContent$lambda$36(z3, z2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RadioboxContent$lambda$36;
                }
            });
        }
    }

    public static final void RadioboxCheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-512914040);
        ComposerKt.sourceInformation(startRestartGroup, "C(RadioboxCheckedPreview)334@9808L76:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-512914040, i, -1, "com.moneyfarm.ds.composables.RadioboxCheckedPreview (Tickers.kt:333)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.m11925getLambda$499361563$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RadioboxCheckedPreview$lambda$37;
                    RadioboxCheckedPreview$lambda$37 = TickersKt.RadioboxCheckedPreview$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RadioboxCheckedPreview$lambda$37;
                }
            });
        }
    }

    public static final void RadioboxUncheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2029353457);
        ComposerKt.sourceInformation(startRestartGroup, "C(RadioboxUncheckedPreview)343@10030L77:Tickers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2029353457, i, -1, "com.moneyfarm.ds.composables.RadioboxUncheckedPreview (Tickers.kt:342)");
            }
            Preview(ComposableSingletons$TickersKt.INSTANCE.m11921getLambda$1890324948$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickersKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RadioboxUncheckedPreview$lambda$38;
                    RadioboxUncheckedPreview$lambda$38 = TickersKt.RadioboxUncheckedPreview$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RadioboxUncheckedPreview$lambda$38;
                }
            });
        }
    }
}
