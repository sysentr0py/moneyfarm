package com.moneyfarm.sections.disinvestment.copies;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;

/* compiled from: DisinvestmentCopies.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/disinvestment/copies/DisinvestmentCopies;", "", "<init>", "()V", "WIZARD_ID", "", "getWIZARD_ID$annotations", "title", "getTitle", "()Ljava/lang/String;", "contactUsTitle", "getContactUsTitle", "CloseConfirmation", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DisinvestmentCopies {
    public static final int $stable = 0;
    public static final DisinvestmentCopies INSTANCE = new DisinvestmentCopies();
    public static final String WIZARD_ID = "disinvestment";

    public static /* synthetic */ void getWIZARD_ID$annotations() {
    }

    private DisinvestmentCopies() {
    }

    public final String getTitle() {
        return MfS.INSTANCE.smithers("disinvestment.breadcrumbs.disinvestment.title", new MfSParam[0]);
    }

    public final String getContactUsTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]);
    }

    /* compiled from: DisinvestmentCopies.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/disinvestment/copies/DisinvestmentCopies$CloseConfirmation;", "", "<init>", "()V", "prefix", "", "getPrefix", "()Ljava/lang/String;", "title", "getTitle", "text", "getText", "ctaNegative", "getCtaNegative", "ctaPositive", "getCtaPositive", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class CloseConfirmation {
        public static final int $stable = 0;
        public static final CloseConfirmation INSTANCE = new CloseConfirmation();

        private CloseConfirmation() {
        }

        private final String getPrefix() {
            return MfS.INSTANCE.smithers("wizard.disinvestment.exitPrompt", new MfSParam[0]);
        }

        public final String getTitle() {
            return MfS.INSTANCE.smithers(getPrefix() + ".title", new MfSParam[0]);
        }

        public final String getText() {
            return MfS.INSTANCE.smithers(getPrefix() + ".markdown", new MfSParam[0]);
        }

        public final String getCtaNegative() {
            return MfS.INSTANCE.smithers(getPrefix() + ".cta.exitWizard", new MfSParam[0]);
        }

        public final String getCtaPositive() {
            return MfS.INSTANCE.smithers(getPrefix() + ".cta.closePrompt", new MfSParam[0]);
        }
    }
}
