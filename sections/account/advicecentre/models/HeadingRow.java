package com.moneyfarm.sections.account.advicecentre.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.account.advicecentre.models.AbsRow;
import com.moneyfarm.ui.models.UiModelCta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeadingRow.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/models/HeadingRow;", "Lcom/moneyfarm/sections/account/advicecentre/models/AbsRow;", "headingTitle", "", "headingRiskIcon", "", "headingRiskLabel", "headingRiskText", "suitableSectionTitle", "suitableSectionText", "showMiFidRedoCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingRiskIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeadingRiskLabel", "getHeadingRiskText", "getSuitableSectionTitle", "getSuitableSectionText", "getShowMiFidRedoCta", "()Lcom/moneyfarm/ui/models/UiModelCta;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HeadingRow extends AbsRow {
    public static final int $stable = 8;
    private final Integer headingRiskIcon;
    private final String headingRiskLabel;
    private final String headingRiskText;
    private final String headingTitle;
    private final UiModelCta showMiFidRedoCta;
    private final String suitableSectionText;
    private final String suitableSectionTitle;

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final Integer getHeadingRiskIcon() {
        return this.headingRiskIcon;
    }

    public final String getHeadingRiskLabel() {
        return this.headingRiskLabel;
    }

    public final String getHeadingRiskText() {
        return this.headingRiskText;
    }

    public final String getSuitableSectionTitle() {
        return this.suitableSectionTitle;
    }

    public final String getSuitableSectionText() {
        return this.suitableSectionText;
    }

    public final UiModelCta getShowMiFidRedoCta() {
        return this.showMiFidRedoCta;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadingRow(String headingTitle, Integer num, String str, String str2, String suitableSectionTitle, String suitableSectionText, UiModelCta uiModelCta) {
        super(AbsRow.Type.InvestorProfile);
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(suitableSectionTitle, "suitableSectionTitle");
        Intrinsics.checkNotNullParameter(suitableSectionText, "suitableSectionText");
        this.headingTitle = headingTitle;
        this.headingRiskIcon = num;
        this.headingRiskLabel = str;
        this.headingRiskText = str2;
        this.suitableSectionTitle = suitableSectionTitle;
        this.suitableSectionText = suitableSectionText;
        this.showMiFidRedoCta = uiModelCta;
    }
}
