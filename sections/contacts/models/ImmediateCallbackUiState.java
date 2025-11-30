package com.moneyfarm.sections.contacts.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImmediateCallbackUiState.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/contacts/models/ImmediateCallbackUiState;", "", "alertMessage", "", "ctaLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlertMessage", "()Ljava/lang/String;", "getCtaLabel", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ImmediateCallbackUiState {
    public static final int $stable = 0;
    private final String alertMessage;
    private final String ctaLabel;

    public static /* synthetic */ ImmediateCallbackUiState copy$default(ImmediateCallbackUiState immediateCallbackUiState, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = immediateCallbackUiState.alertMessage;
        }
        if ((i & 2) != 0) {
            str2 = immediateCallbackUiState.ctaLabel;
        }
        return immediateCallbackUiState.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAlertMessage() {
        return this.alertMessage;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCtaLabel() {
        return this.ctaLabel;
    }

    public final ImmediateCallbackUiState copy(String alertMessage, String ctaLabel) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        return new ImmediateCallbackUiState(alertMessage, ctaLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmediateCallbackUiState)) {
            return false;
        }
        ImmediateCallbackUiState immediateCallbackUiState = (ImmediateCallbackUiState) other;
        return Intrinsics.areEqual(this.alertMessage, immediateCallbackUiState.alertMessage) && Intrinsics.areEqual(this.ctaLabel, immediateCallbackUiState.ctaLabel);
    }

    public int hashCode() {
        return (this.alertMessage.hashCode() * 31) + this.ctaLabel.hashCode();
    }

    public String toString() {
        return "ImmediateCallbackUiState(alertMessage=" + this.alertMessage + ", ctaLabel=" + this.ctaLabel + ")";
    }

    public ImmediateCallbackUiState(String alertMessage, String ctaLabel) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        this.alertMessage = alertMessage;
        this.ctaLabel = ctaLabel;
    }

    public final String getAlertMessage() {
        return this.alertMessage;
    }

    public final String getCtaLabel() {
        return this.ctaLabel;
    }
}
