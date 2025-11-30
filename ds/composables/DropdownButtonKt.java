package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmShapes;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DropdownButton.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"DropdownButton", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "placeholder", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DropdownButtonPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DropdownButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownButton$lambda$3(String str, Modifier modifier, String str2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DropdownButton(str, modifier, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownButtonPreview$lambda$4(int i, Composer composer, int i2) {
        DropdownButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DropdownButton(final String text, Modifier modifier, String str, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str2;
        final Modifier modifier3;
        final String str3;
        ScopeUpdateScope endRestartGroup;
        String str4;
        Modifier modifier4;
        String str5;
        RowScopeInstance rowScopeInstance;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(587461397);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownButton)N(text,modifier,placeholder,onClick)26@1037L6,29@1175L6,31@1256L20,22@905L1330:DropdownButton.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                str2 = str;
                i3 |= startRestartGroup.changed(str2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
                }
                if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        str2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(587461397, i3, -1, "com.moneyfarm.ds.composables.DropdownButton (DropdownButton.kt:21)");
                    }
                    Modifier then = BackgroundKt.m646backgroundbw27NRU$default(BorderKt.border(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(1), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU()), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null).then(companion);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1909702217, "CC(remember):DropdownButton.kt#9igjgp");
                    boolean z = (i3 & 7168) == 2048;
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.DropdownButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit DropdownButton$lambda$1$lambda$0;
                                DropdownButton$lambda$1$lambda$0 = DropdownButtonKt.DropdownButton$lambda$1$lambda$0(Function0.this);
                                return DropdownButton$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(then, false, null, null, null, (Function0) rememberedValue, 15, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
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
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1470619010, "C54@2052L6,51@1929L300:DropdownButton.kt#o4hur0");
                    if (text.length() > 0 || (str4 = str2) == null || str4.length() == 0) {
                        modifier4 = companion;
                        str5 = str2;
                        startRestartGroup.startReplaceGroup(1470653140);
                        ComposerKt.sourceInformation(startRestartGroup, "40@1607L6,35@1417L229");
                        rowScopeInstance = rowScopeInstance2;
                        TextKt.m2626Text4IGK_g(text, RowScope.weight$default(rowScopeInstance2, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, i3 & 14, 0, 131064);
                        startRestartGroup = startRestartGroup;
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(1470910223);
                        ComposerKt.sourceInformation(startRestartGroup, "48@1873L6,43@1676L234");
                        int i6 = (i3 >> 6) & 14;
                        String str6 = str2;
                        modifier4 = companion;
                        TextKt.m2626Text4IGK_g(str6, RowScope.weight$default(rowScopeInstance2, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, i6, 0, 131064);
                        startRestartGroup = startRestartGroup;
                        str5 = str6;
                        startRestartGroup.endReplaceGroup();
                        rowScopeInstance = rowScopeInstance2;
                    }
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("arrow-down-01"), null, PaddingKt.m1225paddingqDBjuR0$default(rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU(), false, 0, startRestartGroup, 48, 48);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str5;
                    modifier3 = modifier4;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    str3 = str2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DropdownButton$lambda$3;
                            DropdownButton$lambda$3 = DropdownButtonKt.DropdownButton$lambda$3(text, modifier3, str3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DropdownButton$lambda$3;
                        }
                    });
                    return;
                }
                return;
            }
            str2 = str;
            if ((i & 3072) == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        str2 = str;
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DropdownButton$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void DropdownButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-443813390);
        ComposerKt.sourceInformation(startRestartGroup, "C(DropdownButtonPreview)64@2316L86:DropdownButton.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-443813390, i, -1, "com.moneyfarm.ds.composables.DropdownButtonPreview (DropdownButton.kt:64)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$DropdownButtonKt.INSTANCE.m11549getLambda$63158026$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.DropdownButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DropdownButtonPreview$lambda$4;
                    DropdownButtonPreview$lambda$4 = DropdownButtonKt.DropdownButtonPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DropdownButtonPreview$lambda$4;
                }
            });
        }
    }
}
