package com.moneyfarm.sections.contacts.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentSummaryUiState.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/AppointmentSummaryUiState;", "", "headingTitle", "", "headingMarkdown", "recapState", "Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "infoMarkdown", "infoCtaOpen", "infoCtaClose", "cta", "Lcom/moneyfarm/sections/contacts/models/CtaData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/contacts/models/CtaData;)V", "getHeadingTitle", "()Ljava/lang/String;", "getHeadingMarkdown", "getRecapState", "()Lcom/moneyfarm/sections/contacts/models/AppointmentRecapCardUiState;", "getInfoMarkdown", "getInfoCtaOpen", "getInfoCtaClose", "getCta", "()Lcom/moneyfarm/sections/contacts/models/CtaData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class AppointmentSummaryUiState {
    public static final int $stable = 8;
    private final CtaData cta;
    private final String headingMarkdown;
    private final String headingTitle;
    private final String infoCtaClose;
    private final String infoCtaOpen;
    private final String infoMarkdown;
    private final AppointmentRecapCardUiState recapState;

    public static /* synthetic */ AppointmentSummaryUiState copy$default(AppointmentSummaryUiState appointmentSummaryUiState, String str, String str2, AppointmentRecapCardUiState appointmentRecapCardUiState, String str3, String str4, String str5, CtaData ctaData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appointmentSummaryUiState.headingTitle;
        }
        if ((i & 2) != 0) {
            str2 = appointmentSummaryUiState.headingMarkdown;
        }
        if ((i & 4) != 0) {
            appointmentRecapCardUiState = appointmentSummaryUiState.recapState;
        }
        if ((i & 8) != 0) {
            str3 = appointmentSummaryUiState.infoMarkdown;
        }
        if ((i & 16) != 0) {
            str4 = appointmentSummaryUiState.infoCtaOpen;
        }
        if ((i & 32) != 0) {
            str5 = appointmentSummaryUiState.infoCtaClose;
        }
        if ((i & 64) != 0) {
            ctaData = appointmentSummaryUiState.cta;
        }
        String str6 = str5;
        CtaData ctaData2 = ctaData;
        String str7 = str4;
        AppointmentRecapCardUiState appointmentRecapCardUiState2 = appointmentRecapCardUiState;
        return appointmentSummaryUiState.copy(str, str2, appointmentRecapCardUiState2, str3, str7, str6, ctaData2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    /* renamed from: component3, reason: from getter */
    public final AppointmentRecapCardUiState getRecapState() {
        return this.recapState;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInfoMarkdown() {
        return this.infoMarkdown;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInfoCtaOpen() {
        return this.infoCtaOpen;
    }

    /* renamed from: component6, reason: from getter */
    public final String getInfoCtaClose() {
        return this.infoCtaClose;
    }

    /* renamed from: component7, reason: from getter */
    public final CtaData getCta() {
        return this.cta;
    }

    public final AppointmentSummaryUiState copy(String headingTitle, String headingMarkdown, AppointmentRecapCardUiState recapState, String infoMarkdown, String infoCtaOpen, String infoCtaClose, CtaData cta) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(recapState, "recapState");
        Intrinsics.checkNotNullParameter(infoMarkdown, "infoMarkdown");
        Intrinsics.checkNotNullParameter(infoCtaOpen, "infoCtaOpen");
        Intrinsics.checkNotNullParameter(infoCtaClose, "infoCtaClose");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new AppointmentSummaryUiState(headingTitle, headingMarkdown, recapState, infoMarkdown, infoCtaOpen, infoCtaClose, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppointmentSummaryUiState)) {
            return false;
        }
        AppointmentSummaryUiState appointmentSummaryUiState = (AppointmentSummaryUiState) other;
        return Intrinsics.areEqual(this.headingTitle, appointmentSummaryUiState.headingTitle) && Intrinsics.areEqual(this.headingMarkdown, appointmentSummaryUiState.headingMarkdown) && Intrinsics.areEqual(this.recapState, appointmentSummaryUiState.recapState) && Intrinsics.areEqual(this.infoMarkdown, appointmentSummaryUiState.infoMarkdown) && Intrinsics.areEqual(this.infoCtaOpen, appointmentSummaryUiState.infoCtaOpen) && Intrinsics.areEqual(this.infoCtaClose, appointmentSummaryUiState.infoCtaClose) && Intrinsics.areEqual(this.cta, appointmentSummaryUiState.cta);
    }

    public int hashCode() {
        return (((((((((((this.headingTitle.hashCode() * 31) + this.headingMarkdown.hashCode()) * 31) + this.recapState.hashCode()) * 31) + this.infoMarkdown.hashCode()) * 31) + this.infoCtaOpen.hashCode()) * 31) + this.infoCtaClose.hashCode()) * 31) + this.cta.hashCode();
    }

    public String toString() {
        return "AppointmentSummaryUiState(headingTitle=" + this.headingTitle + ", headingMarkdown=" + this.headingMarkdown + ", recapState=" + this.recapState + ", infoMarkdown=" + this.infoMarkdown + ", infoCtaOpen=" + this.infoCtaOpen + ", infoCtaClose=" + this.infoCtaClose + ", cta=" + this.cta + ")";
    }

    public AppointmentSummaryUiState(String headingTitle, String headingMarkdown, AppointmentRecapCardUiState recapState, String infoMarkdown, String infoCtaOpen, String infoCtaClose, CtaData cta) {
        Intrinsics.checkNotNullParameter(headingTitle, "headingTitle");
        Intrinsics.checkNotNullParameter(headingMarkdown, "headingMarkdown");
        Intrinsics.checkNotNullParameter(recapState, "recapState");
        Intrinsics.checkNotNullParameter(infoMarkdown, "infoMarkdown");
        Intrinsics.checkNotNullParameter(infoCtaOpen, "infoCtaOpen");
        Intrinsics.checkNotNullParameter(infoCtaClose, "infoCtaClose");
        Intrinsics.checkNotNullParameter(cta, "cta");
        this.headingTitle = headingTitle;
        this.headingMarkdown = headingMarkdown;
        this.recapState = recapState;
        this.infoMarkdown = infoMarkdown;
        this.infoCtaOpen = infoCtaOpen;
        this.infoCtaClose = infoCtaClose;
        this.cta = cta;
    }

    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public final String getHeadingMarkdown() {
        return this.headingMarkdown;
    }

    public final AppointmentRecapCardUiState getRecapState() {
        return this.recapState;
    }

    public final String getInfoMarkdown() {
        return this.infoMarkdown;
    }

    public final String getInfoCtaOpen() {
        return this.infoCtaOpen;
    }

    public final String getInfoCtaClose() {
        return this.infoCtaClose;
    }

    public final CtaData getCta() {
        return this.cta;
    }
}
