package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColoredArea.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aS\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"ColoredArea", "", "modifier", "Landroidx/compose/ui/Modifier;", "spaceColor", "Landroidx/compose/ui/graphics/Color;", OutlinedTextFieldKt.BorderId, "Lcom/moneyfarm/ds/composables/ColoredAreaBorder;", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ColoredArea-8V94_ZQ", "(Landroidx/compose/ui/Modifier;JLcom/moneyfarm/ds/composables/ColoredAreaBorder;Landroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ColoredSpacePreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ColoredAreaKt {

    /* compiled from: ColoredArea.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ColoredAreaBorder.values().length];
            try {
                iArr[ColoredAreaBorder.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColoredAreaBorder.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColoredAreaBorder.Both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ColoredArea_8V94_ZQ$lambda$1(Modifier modifier, long j, ColoredAreaBorder coloredAreaBorder, BorderStroke borderStroke, Function3 function3, int i, int i2, Composer composer, int i3) {
        m11406ColoredArea8V94_ZQ(modifier, j, coloredAreaBorder, borderStroke, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ColoredSpacePreview$lambda$2(int i, Composer composer, int i2) {
        ColoredSpacePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* renamed from: ColoredArea-8V94_ZQ, reason: not valid java name */
    public static final void m11406ColoredArea8V94_ZQ(Modifier modifier, final long j, final ColoredAreaBorder coloredAreaBorder, BorderStroke borderStroke, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        BorderStroke borderStroke2;
        Modifier.Companion companion;
        Modifier.Companion companion2;
        int i4;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1505172059);
        ComposerKt.sourceInformation(startRestartGroup, "C(ColoredArea)N(modifier,spaceColor:c#ui.graphics.Color,border,borderStroke,content)27@1001L640:ColoredArea.kt#o4hur0");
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
            i3 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(coloredAreaBorder == null ? -1 : coloredAreaBorder.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                borderStroke2 = borderStroke;
                if (startRestartGroup.changed(borderStroke2)) {
                    i4 = 2048;
                    i3 |= i4;
                }
            } else {
                borderStroke2 = borderStroke;
            }
            i4 = 1024;
            i3 |= i4;
        } else {
            borderStroke2 = borderStroke;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(content) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "24@929L12");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                companion = modifier2;
            } else {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    borderStroke2 = CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6);
                }
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1505172059, i3, -1, "com.moneyfarm.ds.composables.ColoredArea (ColoredArea.kt:26)");
            }
            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), j, null, 2, null);
            int i6 = coloredAreaBorder != null ? WhenMappings.$EnumSwitchMapping$0[coloredAreaBorder.ordinal()] : -1;
            if (i6 == 1) {
                startRestartGroup.startReplaceGroup(933644412);
                ComposerKt.sourceInformation(startRestartGroup, "33@1206L23");
                companion2 = DSExtensionsKt.topBorder(Modifier.INSTANCE, borderStroke2, startRestartGroup, ((i3 >> 6) & b.p) | 6);
                startRestartGroup.endReplaceGroup();
            } else if (i6 == 2) {
                startRestartGroup.startReplaceGroup(933647007);
                ComposerKt.sourceInformation(startRestartGroup, "34@1287L26");
                companion2 = DSExtensionsKt.bottomBorder(Modifier.INSTANCE, borderStroke2, startRestartGroup, ((i3 >> 6) & b.p) | 6);
                startRestartGroup.endReplaceGroup();
            } else if (i6 == 3) {
                startRestartGroup.startReplaceGroup(933653023);
                ComposerKt.sourceInformation(startRestartGroup, "37@1422L23,38@1475L26");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                int i7 = (i3 >> 6) & b.p;
                companion2 = DSExtensionsKt.bottomBorder(DSExtensionsKt.topBorder(companion3, borderStroke2, startRestartGroup, i7 | 6), borderStroke2, startRestartGroup, i7);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(933654765);
                startRestartGroup.endReplaceGroup();
                companion2 = Modifier.INSTANCE;
            }
            Modifier then = m646backgroundbw27NRU$default.then(companion2).then(companion);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, then);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 801020340, "C44@1623L12:ColoredArea.kt#o4hur0");
            content.invoke(columnScopeInstance, startRestartGroup, Integer.valueOf(6 | ((i3 >> 9) & b.p)));
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        }
        final BorderStroke borderStroke3 = borderStroke2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier3 = companion;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ColoredAreaKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ColoredArea_8V94_ZQ$lambda$1;
                    ColoredArea_8V94_ZQ$lambda$1 = ColoredAreaKt.ColoredArea_8V94_ZQ$lambda$1(Modifier.this, j, coloredAreaBorder, borderStroke3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ColoredArea_8V94_ZQ$lambda$1;
                }
            });
        }
    }

    public static final void ColoredSpacePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1862162517);
        ComposerKt.sourceInformation(startRestartGroup, "C(ColoredSpacePreview)52@1775L975:ColoredArea.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1862162517, i, -1, "com.moneyfarm.ds.composables.ColoredSpacePreview (ColoredArea.kt:52)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ColoredAreaKt.INSTANCE.getLambda$1668283943$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ColoredAreaKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ColoredSpacePreview$lambda$2;
                    ColoredSpacePreview$lambda$2 = ColoredAreaKt.ColoredSpacePreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ColoredSpacePreview$lambda$2;
                }
            });
        }
    }
}
