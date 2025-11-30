package com.moneyfarm.sections.certificates.sell.about.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.sell.SharedComposable;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AboutState.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/models/AboutState;", "", "title", "", "markdown", "primaryCta", "Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;", "secondaryCta", "isCheckboxChecked", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;Z)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getPrimaryCta", "()Lcom/moneyfarm/sections/certificates/sell/SharedComposable$CallToActionUI;", "getSecondaryCta", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AboutState {
    public static final int $stable = 8;
    private final boolean isCheckboxChecked;
    private final String markdown;
    private final SharedComposable.CallToActionUI primaryCta;
    private final SharedComposable.CallToActionUI secondaryCta;
    private final String title;

    public static /* synthetic */ AboutState copy$default(AboutState aboutState, String str, String str2, SharedComposable.CallToActionUI callToActionUI, SharedComposable.CallToActionUI callToActionUI2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aboutState.title;
        }
        if ((i & 2) != 0) {
            str2 = aboutState.markdown;
        }
        if ((i & 4) != 0) {
            callToActionUI = aboutState.primaryCta;
        }
        if ((i & 8) != 0) {
            callToActionUI2 = aboutState.secondaryCta;
        }
        if ((i & 16) != 0) {
            z = aboutState.isCheckboxChecked;
        }
        boolean z2 = z;
        SharedComposable.CallToActionUI callToActionUI3 = callToActionUI;
        return aboutState.copy(str, str2, callToActionUI3, callToActionUI2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* renamed from: component3, reason: from getter */
    public final SharedComposable.CallToActionUI getPrimaryCta() {
        return this.primaryCta;
    }

    /* renamed from: component4, reason: from getter */
    public final SharedComposable.CallToActionUI getSecondaryCta() {
        return this.secondaryCta;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsCheckboxChecked() {
        return this.isCheckboxChecked;
    }

    public final AboutState copy(String title, String markdown, SharedComposable.CallToActionUI primaryCta, SharedComposable.CallToActionUI secondaryCta, boolean isCheckboxChecked) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
        Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
        return new AboutState(title, markdown, primaryCta, secondaryCta, isCheckboxChecked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AboutState)) {
            return false;
        }
        AboutState aboutState = (AboutState) other;
        return Intrinsics.areEqual(this.title, aboutState.title) && Intrinsics.areEqual(this.markdown, aboutState.markdown) && Intrinsics.areEqual(this.primaryCta, aboutState.primaryCta) && Intrinsics.areEqual(this.secondaryCta, aboutState.secondaryCta) && this.isCheckboxChecked == aboutState.isCheckboxChecked;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31) + this.primaryCta.hashCode()) * 31) + this.secondaryCta.hashCode()) * 31) + Boolean.hashCode(this.isCheckboxChecked);
    }

    public String toString() {
        return "AboutState(title=" + this.title + ", markdown=" + this.markdown + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", isCheckboxChecked=" + this.isCheckboxChecked + ")";
    }

    public AboutState(String title, String markdown, SharedComposable.CallToActionUI primaryCta, SharedComposable.CallToActionUI secondaryCta, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(primaryCta, "primaryCta");
        Intrinsics.checkNotNullParameter(secondaryCta, "secondaryCta");
        this.title = title;
        this.markdown = markdown;
        this.primaryCta = primaryCta;
        this.secondaryCta = secondaryCta;
        this.isCheckboxChecked = z;
    }

    public final String getMarkdown() {
        return this.markdown;
    }

    public final SharedComposable.CallToActionUI getPrimaryCta() {
        return this.primaryCta;
    }

    public final SharedComposable.CallToActionUI getSecondaryCta() {
        return this.secondaryCta;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isCheckboxChecked() {
        return this.isCheckboxChecked;
    }
}
