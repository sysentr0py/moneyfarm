package com.moneyfarm.ds.composables;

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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.FaqListStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FAQList.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"FAQListItem", "", "question", "", "isFirst", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "style", "Lcom/moneyfarm/ds/composables/FaqListStyle;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/mikepenz/iconics/typeface/IIcon;Lcom/moneyfarm/ds/composables/FaqListStyle;Landroidx/compose/runtime/Composer;II)V", "FAQListPreview", "(Landroidx/compose/runtime/Composer;I)V", "FAQListAlternatePreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FAQListKt {

    /* compiled from: FAQList.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FaqListStyle.SizeMode.values().length];
            try {
                iArr[FaqListStyle.SizeMode.Padding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FaqListStyle.SizeMode.Height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FAQListAlternatePreview$lambda$5(int i, Composer composer, int i2) {
        FAQListAlternatePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FAQListItem$lambda$3(String str, boolean z, Function0 function0, Modifier modifier, IIcon iIcon, FaqListStyle faqListStyle, int i, int i2, Composer composer, int i3) {
        FAQListItem(str, z, function0, modifier, iIcon, faqListStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FAQListPreview$lambda$4(int i, Composer composer, int i2) {
        FAQListPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FAQListItem(final String question, final boolean z, final Function0<Unit> onClick, Modifier modifier, IIcon iIcon, FaqListStyle faqListStyle, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        IIcon iIcon2;
        FaqListStyle faqListStyle2;
        final Modifier modifier3;
        final IIcon iIcon3;
        final FaqListStyle faqListStyle3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        HugeIcons hugeIcons;
        int i4;
        IIcon iIcon4;
        int i5;
        Modifier.Companion companion2;
        Modifier m1223paddingVpY3zN4$default;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-1186076244);
        ComposerKt.sourceInformation(startRestartGroup, "C(FAQListItem)N(question,isFirst,onClick,modifier,icon,style)67@2518L20,63@2335L904:FAQList.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(question) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if ((i & 24576) != 0) {
                if ((i2 & 16) == 0) {
                    iIcon2 = iIcon;
                    if (startRestartGroup.changedInstance(iIcon2)) {
                        i7 = 16384;
                        i3 |= i7;
                    }
                } else {
                    iIcon2 = iIcon;
                }
                i7 = 8192;
                i3 |= i7;
            } else {
                iIcon2 = iIcon;
            }
            if ((196608 & i) != 0) {
                if ((i2 & 32) == 0) {
                    faqListStyle2 = faqListStyle;
                    if (startRestartGroup.changed(faqListStyle2)) {
                        i6 = 131072;
                        i3 |= i6;
                    }
                } else {
                    faqListStyle2 = faqListStyle;
                }
                i6 = 65536;
                i3 |= i6;
            } else {
                faqListStyle2 = faqListStyle;
            }
            if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "62@2318L9");
                int i9 = i3;
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    int i10 = (i2 & 16) != 0 ? i9 & (-57345) : i9;
                    if ((i2 & 32) != 0) {
                        i10 &= -458753;
                    }
                    Modifier modifier4 = modifier2;
                    i5 = i10;
                    companion = modifier4;
                    iIcon4 = iIcon2;
                } else {
                    companion = i8 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 16) != 0) {
                        hugeIcons = HugeIcons.INSTANCE.getIcon("help-circle");
                        i4 = i9 & (-57345);
                    } else {
                        hugeIcons = iIcon2;
                        i4 = i9;
                    }
                    if ((i2 & 32) != 0) {
                        faqListStyle2 = FaqListStyle.INSTANCE.m12029default(startRestartGroup, 6);
                        i4 &= -458753;
                    }
                    iIcon4 = hugeIcons;
                    i5 = i4;
                }
                FaqListStyle faqListStyle4 = faqListStyle2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1186076244, i5, -1, "com.moneyfarm.ds.composables.FAQListItem (FAQList.kt:62)");
                }
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                if (z) {
                    startRestartGroup.startReplaceGroup(-1652925708);
                    startRestartGroup.endReplaceGroup();
                    companion2 = Modifier.INSTANCE;
                } else {
                    startRestartGroup.startReplaceGroup(-1652927210);
                    ComposerKt.sourceInformation(startRestartGroup, "66@2466L12,66@2437L42");
                    companion2 = DSExtensionsKt.topBorder(Modifier.INSTANCE, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), startRestartGroup, 6);
                    startRestartGroup.endReplaceGroup();
                }
                Modifier then = fillMaxWidth$default.then(companion2);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1652924640, "CC(remember):FAQList.kt#9igjgp");
                boolean z2 = (i5 & 896) == 256;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.FAQListKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FAQListItem$lambda$1$lambda$0;
                            FAQListItem$lambda$1$lambda$0 = FAQListKt.FAQListItem$lambda$1$lambda$0(Function0.this);
                            return FAQListItem$lambda$1$lambda$0;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier m1223paddingVpY3zN4$default2 = PaddingKt.m1223paddingVpY3zN4$default(ClickableKt.m687clickableoSLSa3U$default(then, false, null, null, null, (Function0) rememberedValue, 15, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                int i11 = WhenMappings.$EnumSwitchMapping$0[faqListStyle4.getSizeMode().ordinal()];
                if (i11 == 1) {
                    m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, faqListStyle4.getSizeMode().getDp(), 1, null);
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m1223paddingVpY3zN4$default = SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, faqListStyle4.getSizeMode().getDp());
                }
                Modifier then2 = m1223paddingVpY3zN4$default2.then(m1223paddingVpY3zN4$default);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, then2);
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
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1481677995, "C75@2897L178,85@3190L6,82@3084L149:FAQList.kt#o4hur0");
                Modifier modifier5 = companion;
                TextKt.m2626Text4IGK_g(question, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), faqListStyle4.getTextColor(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, faqListStyle4.getTextStyle(), startRestartGroup, i5 & 14, 0, 65528);
                startRestartGroup = startRestartGroup;
                iIcon3 = iIcon4;
                UniconKt.m12227UniconfWhpE4E(iIcon3, null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, ((i5 >> 12) & 14) | 48, 52);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                faqListStyle3 = faqListStyle4;
                modifier3 = modifier5;
            } else {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                iIcon3 = iIcon2;
                faqListStyle3 = faqListStyle2;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FAQListKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FAQListItem$lambda$3;
                        FAQListItem$lambda$3 = FAQListKt.FAQListItem$lambda$3(question, z, onClick, modifier3, iIcon3, faqListStyle3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FAQListItem$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) != 0) {
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FAQListItem$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void FAQListPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-318386182);
        ComposerKt.sourceInformation(startRestartGroup, "C(FAQListPreview)92@3308L754:FAQList.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-318386182, i, -1, "com.moneyfarm.ds.composables.FAQListPreview (FAQList.kt:92)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FAQListKt.INSTANCE.m11574getLambda$2039415298$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FAQListKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FAQListPreview$lambda$4;
                    FAQListPreview$lambda$4 = FAQListKt.FAQListPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FAQListPreview$lambda$4;
                }
            });
        }
    }

    public static final void FAQListAlternatePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(592493000);
        ComposerKt.sourceInformation(startRestartGroup, "C(FAQListAlternatePreview)122@4138L904:FAQList.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(592493000, i, -1, "com.moneyfarm.ds.composables.FAQListAlternatePreview (FAQList.kt:122)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FAQListKt.INSTANCE.m11573getLambda$172027836$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FAQListKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FAQListAlternatePreview$lambda$5;
                    FAQListAlternatePreview$lambda$5 = FAQListKt.FAQListAlternatePreview$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FAQListAlternatePreview$lambda$5;
                }
            });
        }
    }
}
