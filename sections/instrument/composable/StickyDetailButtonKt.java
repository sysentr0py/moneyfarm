package com.moneyfarm.sections.instrument.composable;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickyDetailButton.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\u0006"}, d2 = {"toButtonSimpleModel", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class StickyDetailButtonKt {
    public static final ButtonSimpleModel toButtonSimpleModel(SectionInstrumentDetail.Performance.Button button, Function0<Unit> onClick) {
        ButtonSimpleStyle.Primary primary;
        Intrinsics.checkNotNullParameter(button, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        if (button instanceof SectionInstrumentDetail.Performance.Button.SellGS) {
            primary = ButtonSimpleStyle.Secondary.INSTANCE;
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.Buy) {
            primary = ButtonSimpleStyle.Primary.INSTANCE;
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.AddToRecurringPlan) {
            primary = ButtonSimpleStyle.Primary.INSTANCE;
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.CreateXOPortfolio) {
            primary = ButtonSimpleStyle.Primary.INSTANCE;
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.Sell) {
            primary = ButtonSimpleStyle.Secondary.INSTANCE;
        } else if (button instanceof SectionInstrumentDetail.Performance.Button.ResumeXOApplication) {
            primary = ButtonSimpleStyle.Primary.INSTANCE;
        } else {
            if (!(button instanceof SectionInstrumentDetail.Performance.Button.FillEtnForm)) {
                throw new NoWhenBranchMatchedException();
            }
            primary = ButtonSimpleStyle.Primary.INSTANCE;
        }
        return new ButtonSimpleModel(button.getTitle(), button.getEnabled(), false, null, null, primary, onClick, 28, null);
    }
}
