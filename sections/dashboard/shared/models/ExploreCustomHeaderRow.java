package com.moneyfarm.sections.dashboard.shared.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExploreCustomHeaderRow.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\fHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "Lcom/moneyfarm/sections/dashboard/shared/models/AbsDashboardViewHolderModel;", "title", "", "subtitle", "journeyTitle", "journeySubtitle", "ctaSeparator", "ctaPrimary", "Lcom/moneyfarm/ui/models/UiModelCta;", "ctaSecondary", "illustration", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ui/models/UiModelCta;Lcom/moneyfarm/ui/models/UiModelCta;I)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getJourneyTitle", "getJourneySubtitle", "getCtaSeparator", "getCtaPrimary", "()Lcom/moneyfarm/ui/models/UiModelCta;", "getCtaSecondary", "getIllustration", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ExploreCustomHeaderRow extends AbsDashboardViewHolderModel {
    public static final int $stable = 8;
    private final UiModelCta ctaPrimary;
    private final UiModelCta ctaSecondary;
    private final String ctaSeparator;
    private final int illustration;
    private final String journeySubtitle;
    private final String journeyTitle;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ ExploreCustomHeaderRow copy$default(ExploreCustomHeaderRow exploreCustomHeaderRow, String str, String str2, String str3, String str4, String str5, UiModelCta uiModelCta, UiModelCta uiModelCta2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exploreCustomHeaderRow.title;
        }
        if ((i2 & 2) != 0) {
            str2 = exploreCustomHeaderRow.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = exploreCustomHeaderRow.journeyTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = exploreCustomHeaderRow.journeySubtitle;
        }
        if ((i2 & 16) != 0) {
            str5 = exploreCustomHeaderRow.ctaSeparator;
        }
        if ((i2 & 32) != 0) {
            uiModelCta = exploreCustomHeaderRow.ctaPrimary;
        }
        if ((i2 & 64) != 0) {
            uiModelCta2 = exploreCustomHeaderRow.ctaSecondary;
        }
        if ((i2 & 128) != 0) {
            i = exploreCustomHeaderRow.illustration;
        }
        UiModelCta uiModelCta3 = uiModelCta2;
        int i3 = i;
        String str6 = str5;
        UiModelCta uiModelCta4 = uiModelCta;
        return exploreCustomHeaderRow.copy(str, str2, str3, str4, str6, uiModelCta4, uiModelCta3, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component3, reason: from getter */
    public final String getJourneyTitle() {
        return this.journeyTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final String getJourneySubtitle() {
        return this.journeySubtitle;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCtaSeparator() {
        return this.ctaSeparator;
    }

    /* renamed from: component6, reason: from getter */
    public final UiModelCta getCtaPrimary() {
        return this.ctaPrimary;
    }

    /* renamed from: component7, reason: from getter */
    public final UiModelCta getCtaSecondary() {
        return this.ctaSecondary;
    }

    /* renamed from: component8, reason: from getter */
    public final int getIllustration() {
        return this.illustration;
    }

    public final ExploreCustomHeaderRow copy(String title, String subtitle, String journeyTitle, String journeySubtitle, String ctaSeparator, UiModelCta ctaPrimary, UiModelCta ctaSecondary, int illustration) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(journeyTitle, "journeyTitle");
        Intrinsics.checkNotNullParameter(journeySubtitle, "journeySubtitle");
        Intrinsics.checkNotNullParameter(ctaSeparator, "ctaSeparator");
        Intrinsics.checkNotNullParameter(ctaPrimary, "ctaPrimary");
        Intrinsics.checkNotNullParameter(ctaSecondary, "ctaSecondary");
        return new ExploreCustomHeaderRow(title, subtitle, journeyTitle, journeySubtitle, ctaSeparator, ctaPrimary, ctaSecondary, illustration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreCustomHeaderRow)) {
            return false;
        }
        ExploreCustomHeaderRow exploreCustomHeaderRow = (ExploreCustomHeaderRow) other;
        return Intrinsics.areEqual(this.title, exploreCustomHeaderRow.title) && Intrinsics.areEqual(this.subtitle, exploreCustomHeaderRow.subtitle) && Intrinsics.areEqual(this.journeyTitle, exploreCustomHeaderRow.journeyTitle) && Intrinsics.areEqual(this.journeySubtitle, exploreCustomHeaderRow.journeySubtitle) && Intrinsics.areEqual(this.ctaSeparator, exploreCustomHeaderRow.ctaSeparator) && Intrinsics.areEqual(this.ctaPrimary, exploreCustomHeaderRow.ctaPrimary) && Intrinsics.areEqual(this.ctaSecondary, exploreCustomHeaderRow.ctaSecondary) && this.illustration == exploreCustomHeaderRow.illustration;
    }

    public int hashCode() {
        return (((((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.journeyTitle.hashCode()) * 31) + this.journeySubtitle.hashCode()) * 31) + this.ctaSeparator.hashCode()) * 31) + this.ctaPrimary.hashCode()) * 31) + this.ctaSecondary.hashCode()) * 31) + Integer.hashCode(this.illustration);
    }

    public String toString() {
        return "ExploreCustomHeaderRow(title=" + this.title + ", subtitle=" + this.subtitle + ", journeyTitle=" + this.journeyTitle + ", journeySubtitle=" + this.journeySubtitle + ", ctaSeparator=" + this.ctaSeparator + ", ctaPrimary=" + this.ctaPrimary + ", ctaSecondary=" + this.ctaSecondary + ", illustration=" + this.illustration + ")";
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getJourneyTitle() {
        return this.journeyTitle;
    }

    public final String getJourneySubtitle() {
        return this.journeySubtitle;
    }

    public final String getCtaSeparator() {
        return this.ctaSeparator;
    }

    public final UiModelCta getCtaPrimary() {
        return this.ctaPrimary;
    }

    public final UiModelCta getCtaSecondary() {
        return this.ctaSecondary;
    }

    public final int getIllustration() {
        return this.illustration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExploreCustomHeaderRow(String title, String subtitle, String journeyTitle, String journeySubtitle, String ctaSeparator, UiModelCta ctaPrimary, UiModelCta ctaSecondary, int i) {
        super(ViewHolderState.READY, null, 2, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(journeyTitle, "journeyTitle");
        Intrinsics.checkNotNullParameter(journeySubtitle, "journeySubtitle");
        Intrinsics.checkNotNullParameter(ctaSeparator, "ctaSeparator");
        Intrinsics.checkNotNullParameter(ctaPrimary, "ctaPrimary");
        Intrinsics.checkNotNullParameter(ctaSecondary, "ctaSecondary");
        this.title = title;
        this.subtitle = subtitle;
        this.journeyTitle = journeyTitle;
        this.journeySubtitle = journeySubtitle;
        this.ctaSeparator = ctaSeparator;
        this.ctaPrimary = ctaPrimary;
        this.ctaSecondary = ctaSecondary;
        this.illustration = i;
    }
}
