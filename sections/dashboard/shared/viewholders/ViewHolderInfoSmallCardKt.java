package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.View;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderInfoSmallCard.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0002\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"SmallCardRow", "", "smallCardRow", "Lcom/moneyfarm/sections/dashboard/shared/models/InfoSmallCardRow;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/dashboard/shared/models/InfoSmallCardRow;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "toCardStyle", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "Lcom/moneyfarm/ui/InfoSmallCard$Style;", "InfoSmallCardCta", "Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;", "(Lcom/moneyfarm/domain/products/ProductUtils$InfoSmallCardUiData$Cta;Landroidx/compose/runtime/Composer;I)V", "InfoSmallCardRowButtonPreview", "(Landroidx/compose/runtime/Composer;I)V", "InfoSmallCardRowLinkPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderInfoSmallCardKt {

    /* compiled from: ViewHolderInfoSmallCard.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InfoSmallCard.Style.values().length];
            try {
                iArr[InfoSmallCard.Style.Surface.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InfoSmallCard.Style.Primary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InfoSmallCard.Style.Tertiary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductUtils.InfoSmallCardUiData.Cta.Style.values().length];
            try {
                iArr2[ProductUtils.InfoSmallCardUiData.Cta.Style.Button.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductUtils.InfoSmallCardUiData.Cta.Style.Link.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardCta$lambda$9(ProductUtils.InfoSmallCardUiData.Cta cta, int i, Composer composer, int i2) {
        InfoSmallCardCta(cta, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardRowButtonPreview$lambda$10(int i, Composer composer, int i2) {
        InfoSmallCardRowButtonPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardRowLinkPreview$lambda$11(int i, Composer composer, int i2) {
        InfoSmallCardRowLinkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallCardRow$lambda$4(InfoSmallCardRow infoSmallCardRow, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SmallCardRow(infoSmallCardRow, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SmallCardRow(final InfoSmallCardRow smallCardRow, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion m687clickableoSLSa3U$default;
        Intrinsics.checkNotNullParameter(smallCardRow, "smallCardRow");
        Composer startRestartGroup = composer.startRestartGroup(-791782511);
        ComposerKt.sourceInformation(startRestartGroup, "C(SmallCardRow)N(smallCardRow,modifier)49@1843L7,60@2277L64,54@2003L344:ViewHolderInfoSmallCard.kt#52jspe");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(smallCardRow) ? 4 : 2) | i;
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
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-791782511, i3, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.SmallCardRow (ViewHolderInfoSmallCard.kt:48)");
                }
                ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localView);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final View view = (View) consume;
                final Function1<View, Unit> onCardClick = smallCardRow.getData().getOnCardClick();
                if (onCardClick == null) {
                    startRestartGroup.startReplaceGroup(-32207739);
                    startRestartGroup.endReplaceGroup();
                    m687clickableoSLSa3U$default = null;
                } else {
                    startRestartGroup.startReplaceGroup(-32207738);
                    ComposerKt.sourceInformation(startRestartGroup, "*52@1959L21");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1345854654, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
                    boolean changed = startRestartGroup.changed(onCardClick) | startRestartGroup.changedInstance(view);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit SmallCardRow$lambda$2$lambda$1$lambda$0;
                                SmallCardRow$lambda$2$lambda$1$lambda$0 = ViewHolderInfoSmallCardKt.SmallCardRow$lambda$2$lambda$1$lambda$0(Function1.this, view);
                                return SmallCardRow$lambda$2$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null);
                    startRestartGroup.endReplaceGroup();
                }
                if (m687clickableoSLSa3U$default == null) {
                    m687clickableoSLSa3U$default = Modifier.INSTANCE;
                }
                InfoSmallCardKt.InfoSmallCard(modifier3.then(m687clickableoSLSa3U$default), smallCardRow.getData().getTitle(), smallCardRow.getData().getText(), smallCardRow.getData().getIllustration(), null, toCardStyle(smallCardRow.getData().getStyle()), ComposableLambdaKt.rememberComposableLambda(-1321240135, true, new Function3() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit SmallCardRow$lambda$3;
                        SmallCardRow$lambda$3 = ViewHolderInfoSmallCardKt.SmallCardRow$lambda$3(InfoSmallCardRow.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return SmallCardRow$lambda$3;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572864, 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit SmallCardRow$lambda$4;
                        SmallCardRow$lambda$4 = ViewHolderInfoSmallCardKt.SmallCardRow$lambda$4(InfoSmallCardRow.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return SmallCardRow$lambda$4;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallCardRow$lambda$2$lambda$1$lambda$0(Function1 function1, View view) {
        function1.invoke(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmallCardRow$lambda$3(InfoSmallCardRow infoSmallCardRow, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C61@2313L18:ViewHolderInfoSmallCard.kt#52jspe");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1321240135, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.SmallCardRow.<anonymous> (ViewHolderInfoSmallCard.kt:61)");
            }
            InfoSmallCardCta(infoSmallCardRow.getData().getCta(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final CardStyle toCardStyle(InfoSmallCard.Style style) {
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            return CardStyle.Surface.INSTANCE;
        }
        if (i == 2) {
            return CardStyle.Primary.INSTANCE;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CardStyle.Tertiary.INSTANCE;
    }

    private static final void InfoSmallCardCta(final ProductUtils.InfoSmallCardUiData.Cta cta, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-63122825);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCardCta)74@2695L7:ViewHolderInfoSmallCard.kt#52jspe");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(cta) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-63122825, i2, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.InfoSmallCardCta (ViewHolderInfoSmallCard.kt:73)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final View view = (View) consume;
            int i3 = WhenMappings.$EnumSwitchMapping$1[cta.getStyle().ordinal()];
            if (i3 == 1) {
                startRestartGroup.startReplaceGroup(-531486387);
                ComposerKt.sourceInformation(startRestartGroup, "76@2819L17,76@2783L54");
                String label = cta.getLabel();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -531485272, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(view) | ((i2 & 14) == 4);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InfoSmallCardCta$lambda$6$lambda$5;
                            InfoSmallCardCta$lambda$6$lambda$5 = ViewHolderInfoSmallCardKt.InfoSmallCardCta$lambda$6$lambda$5(ProductUtils.InfoSmallCardUiData.Cta.this, view);
                            return InfoSmallCardCta$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(label, null, null, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, 0, 254);
                startRestartGroup.endReplaceGroup();
            } else {
                if (i3 != 2) {
                    startRestartGroup.startReplaceGroup(-531488631);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-531482747);
                ComposerKt.sourceInformation(startRestartGroup, "77@2925L17,77@2897L46");
                String label2 = cta.getLabel();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -531481880, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(view) | ((i2 & 14) == 4);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit InfoSmallCardCta$lambda$8$lambda$7;
                            InfoSmallCardCta$lambda$8$lambda$7 = ViewHolderInfoSmallCardKt.InfoSmallCardCta$lambda$8$lambda$7(ProductUtils.InfoSmallCardUiData.Cta.this, view);
                            return InfoSmallCardCta$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LinkSimpleKt.m12065LinkSimple64BRcE(label2, null, 0, null, null, null, null, false, (Function0) rememberedValue2, startRestartGroup, 0, 254);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardCta$lambda$9;
                    InfoSmallCardCta$lambda$9 = ViewHolderInfoSmallCardKt.InfoSmallCardCta$lambda$9(ProductUtils.InfoSmallCardUiData.Cta.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardCta$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardCta$lambda$6$lambda$5(ProductUtils.InfoSmallCardUiData.Cta cta, View view) {
        cta.getOnClick().invoke(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSmallCardCta$lambda$8$lambda$7(ProductUtils.InfoSmallCardUiData.Cta cta, View view) {
        cta.getOnClick().invoke(view);
        return Unit.INSTANCE;
    }

    public static final void InfoSmallCardRowButtonPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1546329147);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCardRowButtonPreview)84@3025L780:ViewHolderInfoSmallCard.kt#52jspe");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1546329147, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.InfoSmallCardRowButtonPreview (ViewHolderInfoSmallCard.kt:83)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ViewHolderInfoSmallCardKt.INSTANCE.m18608getLambda$1543954625$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardRowButtonPreview$lambda$10;
                    InfoSmallCardRowButtonPreview$lambda$10 = ViewHolderInfoSmallCardKt.InfoSmallCardRowButtonPreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardRowButtonPreview$lambda$10;
                }
            });
        }
    }

    public static final void InfoSmallCardRowLinkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(224744627);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSmallCardRowLinkPreview)109@3879L776:ViewHolderInfoSmallCard.kt#52jspe");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(224744627, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.InfoSmallCardRowLinkPreview (ViewHolderInfoSmallCard.kt:108)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ViewHolderInfoSmallCardKt.INSTANCE.getLambda$404768951$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSmallCardRowLinkPreview$lambda$11;
                    InfoSmallCardRowLinkPreview$lambda$11 = ViewHolderInfoSmallCardKt.InfoSmallCardRowLinkPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSmallCardRowLinkPreview$lambda$11;
                }
            });
        }
    }
}
