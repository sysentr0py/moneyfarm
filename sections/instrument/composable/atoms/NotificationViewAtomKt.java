package com.moneyfarm.sections.instrument.composable.atoms;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.ui.models.NotificationUiModelKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: NotificationViewAtom.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"NotificationViewAtom", "", "item", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class NotificationViewAtomKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationViewAtom$lambda$5(SectionInstrumentDetail.Alert alert, Modifier modifier, int i, int i2, Composer composer, int i3) {
        NotificationViewAtom(alert, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NotificationViewAtom(final SectionInstrumentDetail.Alert item, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        AlertCta.FullCard fullCard;
        String ctaLabel;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(805112708);
        ComposerKt.sourceInformation(startRestartGroup, "C(NotificationViewAtom)N(item,modifier)12@527L7,13@539L582:NotificationViewAtom.kt#4ltmz1");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(item) ? 4 : 2) | i;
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
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(805112708, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.NotificationViewAtom (NotificationViewAtom.kt:11)");
                }
                ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localView);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final View view = (View) consume;
                String title = item.getModel().getTitle();
                String text = item.getModel().getText();
                AlertStyle alertType = NotificationUiModelKt.toAlertType(item.getModel().getType(), item.getModel().getCustomUniconsIcon());
                if (item.getModel().getCtaListener() != null && (ctaLabel = item.getModel().getCtaLabel()) != null && (!StringsKt.isBlank(ctaLabel))) {
                    startRestartGroup.startReplaceGroup(2015736763);
                    ComposerKt.sourceInformation(startRestartGroup, "19@863L72");
                    String ctaLabel2 = item.getModel().getCtaLabel();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619214604, "CC(remember):NotificationViewAtom.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(item) | startRestartGroup.changedInstance(view);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.NotificationViewAtomKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit NotificationViewAtom$lambda$1$lambda$0;
                                NotificationViewAtom$lambda$1$lambda$0 = NotificationViewAtomKt.NotificationViewAtom$lambda$1$lambda$0(SectionInstrumentDetail.Alert.this, view);
                                return NotificationViewAtom$lambda$1$lambda$0;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    AlertCta.Link link = new AlertCta.Link(ctaLabel2, null, (Function0) rememberedValue, 2, null);
                    startRestartGroup.endReplaceGroup();
                    fullCard = link;
                } else {
                    startRestartGroup.startReplaceGroup(2015873690);
                    ComposerKt.sourceInformation(startRestartGroup, "");
                    final View.OnClickListener cardListener = item.getModel().getCardListener();
                    AlertCta.FullCard fullCard2 = null;
                    if (cardListener == null) {
                        startRestartGroup.startReplaceGroup(2015910858);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(2015910859);
                        ComposerKt.sourceInformation(startRestartGroup, "*24@1030L61");
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 746440502, "CC(remember):NotificationViewAtom.kt#9igjgp");
                        boolean changedInstance2 = startRestartGroup.changedInstance(cardListener) | startRestartGroup.changedInstance(view);
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.atoms.NotificationViewAtomKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit NotificationViewAtom$lambda$4$lambda$3$lambda$2;
                                    NotificationViewAtom$lambda$4$lambda$3$lambda$2 = NotificationViewAtomKt.NotificationViewAtom$lambda$4$lambda$3$lambda$2(cardListener, view);
                                    return NotificationViewAtom$lambda$4$lambda$3$lambda$2;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        AlertCta.FullCard fullCard3 = new AlertCta.FullCard(null, (Function0) rememberedValue2, 1, null);
                        startRestartGroup.endReplaceGroup();
                        fullCard2 = fullCard3;
                    }
                    startRestartGroup.endReplaceGroup();
                    fullCard = fullCard2;
                }
                AlertKt.Alert(title, text, modifier2, alertType, fullCard, false, startRestartGroup, ((i3 << 3) & 896) | (AlertCta.$stable << 12), 32);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.NotificationViewAtomKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit NotificationViewAtom$lambda$5;
                        NotificationViewAtom$lambda$5 = NotificationViewAtomKt.NotificationViewAtom$lambda$5(SectionInstrumentDetail.Alert.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return NotificationViewAtom$lambda$5;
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
    public static final Unit NotificationViewAtom$lambda$1$lambda$0(SectionInstrumentDetail.Alert alert, View view) {
        alert.getModel().getCtaListener().invoke(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationViewAtom$lambda$4$lambda$3$lambda$2(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        return Unit.INSTANCE;
    }
}
