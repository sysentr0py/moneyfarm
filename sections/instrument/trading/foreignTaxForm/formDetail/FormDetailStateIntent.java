package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FormDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent;", "", "OnUserAcceptForm", "SubmitForm", "OnDownload", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$OnDownload;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$OnUserAcceptForm;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$SubmitForm;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface FormDetailStateIntent {

    /* compiled from: FormDetailViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$OnUserAcceptForm;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent;", "isAccepted", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnUserAcceptForm implements FormDetailStateIntent {
        public static final int $stable = 0;
        private final boolean isAccepted;

        public static /* synthetic */ OnUserAcceptForm copy$default(OnUserAcceptForm onUserAcceptForm, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = onUserAcceptForm.isAccepted;
            }
            return onUserAcceptForm.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsAccepted() {
            return this.isAccepted;
        }

        public final OnUserAcceptForm copy(boolean isAccepted) {
            return new OnUserAcceptForm(isAccepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnUserAcceptForm) && this.isAccepted == ((OnUserAcceptForm) other).isAccepted;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAccepted);
        }

        public String toString() {
            return "OnUserAcceptForm(isAccepted=" + this.isAccepted + ")";
        }

        public OnUserAcceptForm(boolean z) {
            this.isAccepted = z;
        }

        public final boolean isAccepted() {
            return this.isAccepted;
        }
    }

    /* compiled from: FormDetailViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$SubmitForm;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent;", "uuid", "", "<init>", "(Ljava/lang/String;)V", "getUuid", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SubmitForm implements FormDetailStateIntent {
        public static final int $stable = 0;
        private final String uuid;

        public static /* synthetic */ SubmitForm copy$default(SubmitForm submitForm, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = submitForm.uuid;
            }
            return submitForm.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        public final SubmitForm copy(String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            return new SubmitForm(uuid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubmitForm) && Intrinsics.areEqual(this.uuid, ((SubmitForm) other).uuid);
        }

        public int hashCode() {
            return this.uuid.hashCode();
        }

        public String toString() {
            return "SubmitForm(uuid=" + this.uuid + ")";
        }

        public SubmitForm(String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.uuid = uuid;
        }

        public final String getUuid() {
            return this.uuid;
        }
    }

    /* compiled from: FormDetailViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent$OnDownload;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent;", "uuid", "", "<init>", "(Ljava/lang/String;)V", "getUuid", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class OnDownload implements FormDetailStateIntent {
        public static final int $stable = 0;
        private final String uuid;

        public static /* synthetic */ OnDownload copy$default(OnDownload onDownload, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = onDownload.uuid;
            }
            return onDownload.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        public final OnDownload copy(String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            return new OnDownload(uuid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnDownload) && Intrinsics.areEqual(this.uuid, ((OnDownload) other).uuid);
        }

        public int hashCode() {
            return this.uuid.hashCode();
        }

        public String toString() {
            return "OnDownload(uuid=" + this.uuid + ")";
        }

        public OnDownload(String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.uuid = uuid;
        }

        public final String getUuid() {
            return this.uuid;
        }
    }
}
