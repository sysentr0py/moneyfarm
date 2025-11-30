package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EsgScoreData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;", "", "title", "", "text", "rate", "footerLabel", "infoTitle", "infoMarkdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getText", "getRate", "getFooterLabel", "getInfoTitle", "getInfoMarkdown", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class EsgScoreData {
    public static final int $stable = 0;
    private final String footerLabel;
    private final String infoMarkdown;
    private final String infoTitle;
    private final String rate;
    private final String text;
    private final String title;

    public static /* synthetic */ EsgScoreData copy$default(EsgScoreData esgScoreData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = esgScoreData.title;
        }
        if ((i & 2) != 0) {
            str2 = esgScoreData.text;
        }
        if ((i & 4) != 0) {
            str3 = esgScoreData.rate;
        }
        if ((i & 8) != 0) {
            str4 = esgScoreData.footerLabel;
        }
        if ((i & 16) != 0) {
            str5 = esgScoreData.infoTitle;
        }
        if ((i & 32) != 0) {
            str6 = esgScoreData.infoMarkdown;
        }
        String str7 = str5;
        String str8 = str6;
        return esgScoreData.copy(str, str2, str3, str4, str7, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRate() {
        return this.rate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFooterLabel() {
        return this.footerLabel;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInfoTitle() {
        return this.infoTitle;
    }

    /* renamed from: component6, reason: from getter */
    public final String getInfoMarkdown() {
        return this.infoMarkdown;
    }

    public final EsgScoreData copy(String title, String text, String rate, String footerLabel, String infoTitle, String infoMarkdown) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(rate, "rate");
        Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
        Intrinsics.checkNotNullParameter(infoTitle, "infoTitle");
        Intrinsics.checkNotNullParameter(infoMarkdown, "infoMarkdown");
        return new EsgScoreData(title, text, rate, footerLabel, infoTitle, infoMarkdown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EsgScoreData)) {
            return false;
        }
        EsgScoreData esgScoreData = (EsgScoreData) other;
        return Intrinsics.areEqual(this.title, esgScoreData.title) && Intrinsics.areEqual(this.text, esgScoreData.text) && Intrinsics.areEqual(this.rate, esgScoreData.rate) && Intrinsics.areEqual(this.footerLabel, esgScoreData.footerLabel) && Intrinsics.areEqual(this.infoTitle, esgScoreData.infoTitle) && Intrinsics.areEqual(this.infoMarkdown, esgScoreData.infoMarkdown);
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.text.hashCode()) * 31) + this.rate.hashCode()) * 31) + this.footerLabel.hashCode()) * 31) + this.infoTitle.hashCode()) * 31) + this.infoMarkdown.hashCode();
    }

    public String toString() {
        return "EsgScoreData(title=" + this.title + ", text=" + this.text + ", rate=" + this.rate + ", footerLabel=" + this.footerLabel + ", infoTitle=" + this.infoTitle + ", infoMarkdown=" + this.infoMarkdown + ")";
    }

    public EsgScoreData(String title, String text, String rate, String footerLabel, String infoTitle, String infoMarkdown) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(rate, "rate");
        Intrinsics.checkNotNullParameter(footerLabel, "footerLabel");
        Intrinsics.checkNotNullParameter(infoTitle, "infoTitle");
        Intrinsics.checkNotNullParameter(infoMarkdown, "infoMarkdown");
        this.title = title;
        this.text = text;
        this.rate = rate;
        this.footerLabel = footerLabel;
        this.infoTitle = infoTitle;
        this.infoMarkdown = infoMarkdown;
    }

    public final String getFooterLabel() {
        return this.footerLabel;
    }

    public final String getInfoMarkdown() {
        return this.infoMarkdown;
    }

    public final String getInfoTitle() {
        return this.infoTitle;
    }

    public final String getRate() {
        return this.rate;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }
}
