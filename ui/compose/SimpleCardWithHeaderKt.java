package com.moneyfarm.ui.compose;

import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.profileinstaller.ProfileVerifier;
import coil3.disk.DiskLruCache;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleCardWithHeader.kt */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a4\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\u001aR\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0011\u001a~\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u001d2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aT\u0010 \u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010%\u001a\r\u0010'\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010%¨\u0006(²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002"}, d2 = {"SimpleCardSection", "", "modifier", "Landroidx/compose/ui/Modifier;", "headerTitle", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SimpleCardSectionWithLink", "headerCta", "Lcom/moneyfarm/ds/composables/models/LinkSimpleModel;", "titleCta", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/moneyfarm/ds/composables/models/LinkSimpleModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "InfoIcon", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SimpleSectionCardSegmented", "segmentVariant", "Lcom/moneyfarm/ds/composables/Variant;", "segments", "", "selectedSegment", "", "footerLink", "segmentWidth", "Landroidx/compose/ui/unit/Dp;", "onSegmentSelected", "Lkotlin/Function1;", "SimpleSectionCardSegmented-V-95POc", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/moneyfarm/ds/composables/Variant;Ljava/util/List;ILcom/moneyfarm/ds/composables/models/LinkSimpleModel;FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SimpleCardSectionScaffold", "title", "footer", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SimpleCardWithHeaderPreview", "(Landroidx/compose/runtime/Composer;I)V", "SimpleCardWithHeaderAndLinkPreview", "SimpleCardWithHeaderSegmentedControlsPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SimpleCardWithHeaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoIcon$lambda$7(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InfoIcon(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSection$lambda$1(Modifier modifier, String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        SimpleCardSection(modifier, str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSectionScaffold$lambda$19(Modifier modifier, Function2 function2, Function2 function22, Function2 function23, int i, int i2, Composer composer, int i3) {
        SimpleCardSectionScaffold(modifier, function2, function22, function23, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSectionWithLink$lambda$6(Modifier modifier, String str, LinkSimpleModel linkSimpleModel, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        SimpleCardSectionWithLink(modifier, str, linkSimpleModel, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderAndLinkPreview$lambda$21(int i, Composer composer, int i2) {
        SimpleCardWithHeaderAndLinkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderPreview$lambda$20(int i, Composer composer, int i2) {
        SimpleCardWithHeaderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$29(int i, Composer composer, int i2) {
        SimpleCardWithHeaderSegmentedControlsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleSectionCardSegmented_V_95POc$lambda$13(Modifier modifier, String str, Variant variant, List list, int i, LinkSimpleModel linkSimpleModel, float f, Function1 function1, Function2 function2, int i2, int i3, Composer composer, int i4) {
        m21343SimpleSectionCardSegmentedV95POc(modifier, str, variant, list, i, linkSimpleModel, f, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void SimpleCardSection(Modifier modifier, final String str, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-847910386);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardSection)N(modifier,headerTitle,content)44@2009L82,42@1945L171:SimpleCardWithHeader.kt#b118cj");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-847910386, i3, -1, "com.moneyfarm.ui.compose.SimpleCardSection (SimpleCardWithHeader.kt:42)");
            }
            SimpleCardSectionScaffold(modifier3, ComposableLambdaKt.rememberComposableLambda(-599383743, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardSection$lambda$0;
                    SimpleCardSection$lambda$0 = SimpleCardWithHeaderKt.SimpleCardSection$lambda$0(str, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardSection$lambda$0;
                }
            }, startRestartGroup, 54), null, content, startRestartGroup, (i3 & 14) | 48 | ((i3 << 3) & 7168), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardSection$lambda$1;
                    SimpleCardSection$lambda$1 = SimpleCardWithHeaderKt.SimpleCardSection$lambda$1(Modifier.this, str, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardSection$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSection$lambda$0(String str, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C:SimpleCardWithHeader.kt#b118cj");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-599383743, i, -1, "com.moneyfarm.ui.compose.SimpleCardSection.<anonymous> (SimpleCardWithHeader.kt:45)");
            }
            if (str != null) {
                composer2.startReplaceGroup(-2062002248);
                ComposerKt.sourceInformation(composer2, "46@2058L17");
                TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                composer2 = composer2;
            } else {
                composer2.startReplaceGroup(-2064032159);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SimpleCardSectionWithLink(Modifier modifier, final String str, LinkSimpleModel linkSimpleModel, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        LinkSimpleModel linkSimpleModel2;
        int i4;
        Function0<Unit> function02;
        final Modifier modifier2;
        final LinkSimpleModel linkSimpleModel3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(27952625);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardSectionWithLink)N(modifier,headerTitle,headerCta,titleCta,content)56@2381L762,54@2320L856:SimpleCardWithHeader.kt#b118cj");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            linkSimpleModel2 = linkSimpleModel;
            i3 |= startRestartGroup.changed(linkSimpleModel2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(content) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier2 = modifier;
                    linkSimpleModel3 = linkSimpleModel2;
                    function03 = function02;
                } else {
                    if (i5 != 0) {
                        modifier = Modifier.INSTANCE;
                    }
                    Modifier modifier3 = modifier;
                    final LinkSimpleModel linkSimpleModel4 = i6 != 0 ? null : linkSimpleModel2;
                    final Function0<Unit> function04 = i4 == 0 ? function02 : null;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(27952625, i3, -1, "com.moneyfarm.ui.compose.SimpleCardSectionWithLink (SimpleCardWithHeader.kt:54)");
                    }
                    SimpleCardSectionScaffold(modifier3, ComposableLambdaKt.rememberComposableLambda(1792749668, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SimpleCardSectionWithLink$lambda$5;
                            SimpleCardSectionWithLink$lambda$5 = SimpleCardWithHeaderKt.SimpleCardSectionWithLink$lambda$5(str, linkSimpleModel4, function04, (Composer) obj, ((Integer) obj2).intValue());
                            return SimpleCardSectionWithLink$lambda$5;
                        }
                    }, startRestartGroup, 54), null, content, startRestartGroup, (i3 & 14) | 48 | ((i3 >> 3) & 7168), 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function03 = function04;
                    modifier2 = modifier3;
                    linkSimpleModel3 = linkSimpleModel4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SimpleCardSectionWithLink$lambda$6;
                            SimpleCardSectionWithLink$lambda$6 = SimpleCardWithHeaderKt.SimpleCardSectionWithLink$lambda$6(Modifier.this, str, linkSimpleModel3, function03, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return SimpleCardSectionWithLink$lambda$6;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if ((i & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        linkSimpleModel2 = linkSimpleModel;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function02 = function0;
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSectionWithLink$lambda$5(String str, LinkSimpleModel linkSimpleModel, Function0 function0, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C57@2395L738:SimpleCardWithHeader.kt#b118cj");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1792749668, i, -1, "com.moneyfarm.ui.compose.SimpleCardSectionWithLink.<anonymous> (SimpleCardWithHeader.kt:57)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1941410792, "C:SimpleCardWithHeader.kt#b118cj");
            if (str != null) {
                composer2.startReplaceGroup(-1941391976);
                ComposerKt.sourceInformation(composer2, "59@2587L346");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -2024970924, "C62@2711L17:SimpleCardWithHeader.kt#b118cj");
                TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer2 = composer;
                if (function0 != null) {
                    composer2.startReplaceGroup(-2024909421);
                    ComposerKt.sourceInformation(composer2, "64@2805L80");
                    InfoIcon(function0, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 2, null), composer2, 0, 0);
                } else {
                    composer2.startReplaceGroup(-2027667429);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1941012939);
                ComposerKt.sourceInformation(composer2, "68@2979L9");
                SpacersKt.Spacer2(composer2, 0);
                composer2.endReplaceGroup();
            }
            if (linkSimpleModel == null) {
                composer2.startReplaceGroup(-1940916840);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1940916839);
                ComposerKt.sourceInformation(composer2, "*71@3080L21");
                LinkSimpleKt.m12066LinkSimpleD30ufTU(linkSimpleModel, null, 0, null, null, composer2, 0, 30);
                composer.endReplaceGroup();
            }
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoIcon(final Function0<Unit> onClick, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1139982114);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoIcon)N(onClick,modifier)83@3376L6,80@3261L268:SimpleCardWithHeader.kt#b118cj");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1139982114, i3, -1, "com.moneyfarm.ui.compose.InfoIcon (SimpleCardWithHeader.kt:79)");
                }
                modifier3 = companion;
                composer2 = startRestartGroup;
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), "", SizeKt.m1273size3ABfNKs(ClickableKt.m687clickableoSLSa3U$default(modifier3, false, null, null, null, onClick, 15, null), Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoIcon$lambda$7;
                        InfoIcon$lambda$7 = SimpleCardWithHeaderKt.InfoIcon$lambda$7(Function0.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoIcon$lambda$7;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0164  */
    /* renamed from: SimpleSectionCardSegmented-V-95POc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m21343SimpleSectionCardSegmentedV95POc(Modifier modifier, final String str, final Variant segmentVariant, final List<String> segments, final int i, LinkSimpleModel linkSimpleModel, float f, final Function1<? super Integer, Unit> onSegmentSelected, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        int i5;
        final LinkSimpleModel linkSimpleModel2;
        float f2;
        Composer composer2;
        final Modifier modifier3;
        final float f3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        final float m12351getXxxxlD9Ej5fM;
        int i6;
        Intrinsics.checkNotNullParameter(segmentVariant, "segmentVariant");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(onSegmentSelected, "onSegmentSelected");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(435060838);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleSectionCardSegmented)N(modifier,headerTitle,segmentVariant,segments,selectedSegment,footerLink,segmentWidth:c#ui.unit.Dp,onSegmentSelected,content)104@3949L594,102@3885L870:SimpleCardWithHeader.kt#b118cj");
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? startRestartGroup.changed(segmentVariant) : startRestartGroup.changedInstance(segmentVariant) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(segments) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 = i;
            i4 |= startRestartGroup.changed(i5) ? 16384 : 8192;
        } else {
            i5 = i;
        }
        int i8 = i3 & 32;
        if (i8 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & i2) == 0) {
            linkSimpleModel2 = linkSimpleModel;
            i4 |= startRestartGroup.changed(linkSimpleModel2) ? 131072 : 65536;
            if ((1572864 & i2) != 0) {
                if ((i3 & 64) == 0) {
                    f2 = f;
                    if (startRestartGroup.changed(f2)) {
                        i6 = 1048576;
                        i4 |= i6;
                    }
                } else {
                    f2 = f;
                }
                i6 = 524288;
                i4 |= i6;
            } else {
                f2 = f;
            }
            if ((12582912 & i2) == 0) {
                i4 |= startRestartGroup.changedInstance(onSegmentSelected) ? 8388608 : 4194304;
            }
            if ((100663296 & i2) == 0) {
                i4 |= startRestartGroup.changedInstance(content) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if (!startRestartGroup.shouldExecute((38347923 & i4) == 38347922, i4 & 1)) {
                startRestartGroup.startDefaults();
                ComposableLambda composableLambda = null;
                if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                    }
                    modifier4 = modifier2;
                } else {
                    Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i8 != 0) {
                        linkSimpleModel2 = null;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        modifier4 = companion;
                        m12351getXxxxlD9Ej5fM = Dimens.Spacing.INSTANCE.m12351getXxxxlD9Ej5fM();
                        int i9 = i4;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(435060838, i9, -1, "com.moneyfarm.ui.compose.SimpleSectionCardSegmented (SimpleCardWithHeader.kt:102)");
                        }
                        if (linkSimpleModel2 != null) {
                            startRestartGroup.startReplaceGroup(-1312817989);
                        } else {
                            startRestartGroup.startReplaceGroup(-1312817988);
                            ComposerKt.sourceInformation(startRestartGroup, "*122@4607L140");
                            composableLambda = ComposableLambdaKt.rememberComposableLambda(1885575335, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit SimpleSectionCardSegmented_V_95POc$lambda$10$lambda$9;
                                    SimpleSectionCardSegmented_V_95POc$lambda$10$lambda$9 = SimpleCardWithHeaderKt.SimpleSectionCardSegmented_V_95POc$lambda$10$lambda$9(LinkSimpleModel.this, (Composer) obj, ((Integer) obj2).intValue());
                                    return SimpleSectionCardSegmented_V_95POc$lambda$10$lambda$9;
                                }
                            }, startRestartGroup, 54);
                        }
                        startRestartGroup.endReplaceGroup();
                        final int i10 = i5;
                        float f4 = m12351getXxxxlD9Ej5fM;
                        composer2 = startRestartGroup;
                        Modifier modifier5 = modifier4;
                        SimpleCardSectionScaffold(modifier5, ComposableLambdaKt.rememberComposableLambda(-1967199277, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit SimpleSectionCardSegmented_V_95POc$lambda$12;
                                SimpleSectionCardSegmented_V_95POc$lambda$12 = SimpleCardWithHeaderKt.SimpleSectionCardSegmented_V_95POc$lambda$12(str, m12351getXxxxlD9Ej5fM, segmentVariant, segments, i10, onSegmentSelected, (Composer) obj, ((Integer) obj2).intValue());
                                return SimpleSectionCardSegmented_V_95POc$lambda$12;
                            }
                        }, startRestartGroup, 54), composableLambda, content, composer2, (i9 & 14) | 48 | ((i9 >> 15) & 7168), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier5;
                        f3 = f4;
                    } else {
                        modifier4 = companion;
                    }
                }
                m12351getXxxxlD9Ej5fM = f2;
                int i92 = i4;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                if (linkSimpleModel2 != null) {
                }
                startRestartGroup.endReplaceGroup();
                final int i102 = i5;
                float f42 = m12351getXxxxlD9Ej5fM;
                composer2 = startRestartGroup;
                Modifier modifier52 = modifier4;
                SimpleCardSectionScaffold(modifier52, ComposableLambdaKt.rememberComposableLambda(-1967199277, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SimpleSectionCardSegmented_V_95POc$lambda$12;
                        SimpleSectionCardSegmented_V_95POc$lambda$12 = SimpleCardWithHeaderKt.SimpleSectionCardSegmented_V_95POc$lambda$12(str, m12351getXxxxlD9Ej5fM, segmentVariant, segments, i102, onSegmentSelected, (Composer) obj, ((Integer) obj2).intValue());
                        return SimpleSectionCardSegmented_V_95POc$lambda$12;
                    }
                }, startRestartGroup, 54), composableLambda, content, composer2, (i92 & 14) | 48 | ((i92 >> 15) & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
                modifier3 = modifier52;
                f3 = f42;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                f3 = f2;
            }
            final LinkSimpleModel linkSimpleModel3 = linkSimpleModel2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SimpleSectionCardSegmented_V_95POc$lambda$13;
                        SimpleSectionCardSegmented_V_95POc$lambda$13 = SimpleCardWithHeaderKt.SimpleSectionCardSegmented_V_95POc$lambda$13(Modifier.this, str, segmentVariant, segments, i, linkSimpleModel3, f3, onSegmentSelected, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return SimpleSectionCardSegmented_V_95POc$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        linkSimpleModel2 = linkSimpleModel;
        if ((1572864 & i2) != 0) {
        }
        if ((12582912 & i2) == 0) {
        }
        if ((100663296 & i2) == 0) {
        }
        if (!startRestartGroup.shouldExecute((38347923 & i4) == 38347922, i4 & 1)) {
        }
        final LinkSimpleModel linkSimpleModel32 = linkSimpleModel2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleSectionCardSegmented_V_95POc$lambda$12(String str, float f, Variant variant, List list, int i, Function1 function1, Composer composer, int i2) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C105@3959L578:SimpleCardWithHeader.kt#b118cj");
        if (!composer2.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967199277, i2, -1, "com.moneyfarm.ui.compose.SimpleSectionCardSegmented.<anonymous> (SimpleCardWithHeader.kt:105)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 724645801, "C111@4254L273:SimpleCardWithHeader.kt#b118cj");
            if (str != null) {
                composer2.startReplaceGroup(724658882);
                ComposerKt.sourceInformation(composer2, "107@4143L17");
                TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(724713814);
                ComposerKt.sourceInformation(composer2, "109@4198L9");
                SpacersKt.Spacer2(composer2, 0);
                composer2.endReplaceGroup();
            }
            SegmentedControlKt.SegmentedControl(variant, list, SizeKt.m1270requiredWidth3ABfNKs(Modifier.INSTANCE, f), i, function1, composer2, Variant.$stable, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleSectionCardSegmented_V_95POc$lambda$10$lambda$9(LinkSimpleModel linkSimpleModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@4621L116:SimpleCardWithHeader.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1885575335, i, -1, "com.moneyfarm.ui.compose.SimpleSectionCardSegmented.<anonymous>.<anonymous> (SimpleCardWithHeader.kt:123)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(end, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1601254446, "C124@4709L14:SimpleCardWithHeader.kt#b118cj");
            LinkSimpleKt.m12066LinkSimpleD30ufTU(linkSimpleModel, null, 0, null, null, composer, 0, 30);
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SimpleCardSectionScaffold(Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> title, Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i4;
        final Modifier.Companion companion;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-646872177);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardSectionScaffold)N(modifier,title,footer,content)132@4951L628:SimpleCardWithHeader.kt#b118cj");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(title) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function22 = function2;
            i3 |= startRestartGroup.changedInstance(function22) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
                function23 = function22;
            } else {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                Function2<? super Composer, ? super Integer, Unit> function24 = i6 != 0 ? null : function22;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-646872177, i4, -1, "com.moneyfarm.ui.compose.SimpleCardSectionScaffold (SimpleCardWithHeader.kt:132)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -106511179, "C134@5129L10,135@5198L6,136@5234L67,133@5052L249,147@5476L72,142@5311L237:SimpleCardWithHeader.kt#b118cj");
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6()), ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU()))}, ComposableLambdaKt.rememberComposableLambda(-1554326587, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SimpleCardSectionScaffold$lambda$18$lambda$15;
                        SimpleCardSectionScaffold$lambda$18$lambda$15 = SimpleCardWithHeaderKt.SimpleCardSectionScaffold$lambda$18$lambda$15(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                        return SimpleCardSectionScaffold$lambda$18$lambda$15;
                    }
                }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(AnimationModifierKt.animateContentSize$default(Modifier.INSTANCE, null, null, 3, null), 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(119701751, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SimpleCardSectionScaffold$lambda$18$lambda$17;
                        SimpleCardSectionScaffold$lambda$18$lambda$17 = SimpleCardWithHeaderKt.SimpleCardSectionScaffold$lambda$18$lambda$17(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                        return SimpleCardSectionScaffold$lambda$18$lambda$17;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 4);
                if (function24 == null) {
                    startRestartGroup.startReplaceGroup(-106018188);
                } else {
                    startRestartGroup.startReplaceGroup(-1527440595);
                    ComposerKt.sourceInformation(startRestartGroup, "152@5565L8");
                    function24.invoke(startRestartGroup, Integer.valueOf((i4 >> 6) & 14));
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function23 = function24;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SimpleCardSectionScaffold$lambda$19;
                        SimpleCardSectionScaffold$lambda$19 = SimpleCardWithHeaderKt.SimpleCardSectionScaffold$lambda$19(Modifier.this, title, function23, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return SimpleCardSectionScaffold$lambda$19;
                    }
                });
                return;
            }
            return;
        }
        function22 = function2;
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSectionScaffold$lambda$18$lambda$15(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@5248L43:SimpleCardWithHeader.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1554326587, i, -1, "com.moneyfarm.ui.compose.SimpleCardSectionScaffold.<anonymous>.<anonymous> (SimpleCardWithHeader.kt:137)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1468914063, "C138@5270L7:SimpleCardWithHeader.kt#b118cj");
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardSectionScaffold$lambda$18$lambda$17(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C148@5490L48:SimpleCardWithHeader.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(119701751, i, -1, "com.moneyfarm.ui.compose.SimpleCardSectionScaffold.<anonymous>.<anonymous> (SimpleCardWithHeader.kt:148)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2101946547, "C149@5515L9:SimpleCardWithHeader.kt#b118cj");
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

    public static final void SimpleCardWithHeaderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1099785251);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardWithHeaderPreview)158@5642L163:SimpleCardWithHeader.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1099785251, i, -1, "com.moneyfarm.ui.compose.SimpleCardWithHeaderPreview (SimpleCardWithHeader.kt:157)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SimpleCardWithHeaderKt.INSTANCE.m21322getLambda$1209159967$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardWithHeaderPreview$lambda$20;
                    SimpleCardWithHeaderPreview$lambda$20 = SimpleCardWithHeaderKt.SimpleCardWithHeaderPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardWithHeaderPreview$lambda$20;
                }
            });
        }
    }

    public static final void SimpleCardWithHeaderAndLinkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1000027950);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardWithHeaderAndLinkPreview)170@5877L320:SimpleCardWithHeader.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1000027950, i, -1, "com.moneyfarm.ui.compose.SimpleCardWithHeaderAndLinkPreview (SimpleCardWithHeader.kt:169)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SimpleCardWithHeaderKt.INSTANCE.m21326getLambda$1872557746$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardWithHeaderAndLinkPreview$lambda$21;
                    SimpleCardWithHeaderAndLinkPreview$lambda$21 = SimpleCardWithHeaderKt.SimpleCardWithHeaderAndLinkPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardWithHeaderAndLinkPreview$lambda$21;
                }
            });
        }
    }

    public static final void SimpleCardWithHeaderSegmentedControlsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(455461819);
        ComposerKt.sourceInformation(startRestartGroup, "C(SimpleCardWithHeaderSegmentedControlsPreview)186@6302L33,187@6355L515,187@6340L530:SimpleCardWithHeader.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455461819, i, -1, "com.moneyfarm.ui.compose.SimpleCardWithHeaderSegmentedControlsPreview (SimpleCardWithHeader.kt:185)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -387852868, "CC(remember):SimpleCardWithHeader.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-853892809, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28;
                    SimpleCardWithHeaderSegmentedControlsPreview$lambda$28 = SimpleCardWithHeaderKt.SimpleCardWithHeaderSegmentedControlsPreview$lambda$28(MutableIntState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardWithHeaderSegmentedControlsPreview$lambda$28;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$29;
                    SimpleCardWithHeaderSegmentedControlsPreview$lambda$29 = SimpleCardWithHeaderKt.SimpleCardWithHeaderSegmentedControlsPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardWithHeaderSegmentedControlsPreview$lambda$29;
                }
            });
        }
    }

    private static final int SimpleCardWithHeaderSegmentedControlsPreview$lambda$23(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28(final MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C188@6373L491,188@6365L499:SimpleCardWithHeader.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-853892809, i, -1, "com.moneyfarm.ui.compose.SimpleCardWithHeaderSegmentedControlsPreview.<anonymous> (SimpleCardWithHeader.kt:188)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1467135355, true, new Function2() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27;
                    SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27 = SimpleCardWithHeaderKt.SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27(MutableIntState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27(final MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C190@6484L10,195@6727L60,189@6387L467:SimpleCardWithHeader.kt#b118cj");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1467135355, i, -1, "com.moneyfarm.ui.compose.SimpleCardWithHeaderSegmentedControlsPreview.<anonymous>.<anonymous> (SimpleCardWithHeader.kt:189)");
            }
            Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composer, 6));
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new String[]{DiskLruCache.VERSION, ExifInterface.GPS_MEASUREMENT_2D});
            int SimpleCardWithHeaderSegmentedControlsPreview$lambda$23 = SimpleCardWithHeaderSegmentedControlsPreview$lambda$23(mutableIntState);
            ComposerKt.sourceInformationMarkerStart(composer, 1167814455, "CC(remember):SimpleCardWithHeader.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ui.compose.SimpleCardWithHeaderKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27$lambda$26$lambda$25;
                        SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27$lambda$26$lambda$25 = SimpleCardWithHeaderKt.SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27$lambda$26$lambda$25(MutableIntState.this, ((Integer) obj).intValue());
                        return SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27$lambda$26$lambda$25;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m21343SimpleSectionCardSegmentedV95POc(windowInsetsPadding, "Header Title", secondary, listOf, SimpleCardWithHeaderSegmentedControlsPreview$lambda$23, null, 0.0f, (Function1) rememberedValue, ComposableSingletons$SimpleCardWithHeaderKt.INSTANCE.m21323getLambda$1245938465$app_playStoreRelease(), composer, (Variant.Secondary.$stable << 6) | 113249328, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SimpleCardWithHeaderSegmentedControlsPreview$lambda$28$lambda$27$lambda$26$lambda$25(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }
}
