package com.moneyfarm.domain.entities.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.user.Citizenship;
import com.moneyfarm.domain.entities.user.TaxResidence;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentStatus;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserForm.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/domain/entities/trading/UserForm;", "", "fullName", "", "citizenship", "Lcom/moneyfarm/domain/entities/user/Citizenship;", "taxResidence", "Lcom/moneyfarm/domain/entities/user/TaxResidence;", "status", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/user/Citizenship;Lcom/moneyfarm/domain/entities/user/TaxResidence;Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;)V", "getFullName", "()Ljava/lang/String;", "getCitizenship", "()Lcom/moneyfarm/domain/entities/user/Citizenship;", "getTaxResidence", "()Lcom/moneyfarm/domain/entities/user/TaxResidence;", "getStatus", "()Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class UserForm {
    private final Citizenship citizenship;
    private final String fullName;
    private final TaxReliefDocumentStatus status;
    private final TaxResidence taxResidence;

    public static /* synthetic */ UserForm copy$default(UserForm userForm, String str, Citizenship citizenship, TaxResidence taxResidence, TaxReliefDocumentStatus taxReliefDocumentStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userForm.fullName;
        }
        if ((i & 2) != 0) {
            citizenship = userForm.citizenship;
        }
        if ((i & 4) != 0) {
            taxResidence = userForm.taxResidence;
        }
        if ((i & 8) != 0) {
            taxReliefDocumentStatus = userForm.status;
        }
        return userForm.copy(str, citizenship, taxResidence, taxReliefDocumentStatus);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* renamed from: component2, reason: from getter */
    public final Citizenship getCitizenship() {
        return this.citizenship;
    }

    /* renamed from: component3, reason: from getter */
    public final TaxResidence getTaxResidence() {
        return this.taxResidence;
    }

    /* renamed from: component4, reason: from getter */
    public final TaxReliefDocumentStatus getStatus() {
        return this.status;
    }

    public final UserForm copy(String fullName, Citizenship citizenship, TaxResidence taxResidence, TaxReliefDocumentStatus status) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(status, "status");
        return new UserForm(fullName, citizenship, taxResidence, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserForm)) {
            return false;
        }
        UserForm userForm = (UserForm) other;
        return Intrinsics.areEqual(this.fullName, userForm.fullName) && Intrinsics.areEqual(this.citizenship, userForm.citizenship) && Intrinsics.areEqual(this.taxResidence, userForm.taxResidence) && this.status == userForm.status;
    }

    public int hashCode() {
        int hashCode = this.fullName.hashCode() * 31;
        Citizenship citizenship = this.citizenship;
        return ((((hashCode + (citizenship == null ? 0 : citizenship.hashCode())) * 31) + this.taxResidence.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "UserForm(fullName=" + this.fullName + ", citizenship=" + this.citizenship + ", taxResidence=" + this.taxResidence + ", status=" + this.status + ")";
    }

    public UserForm(String fullName, Citizenship citizenship, TaxResidence taxResidence, TaxReliefDocumentStatus status) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(taxResidence, "taxResidence");
        Intrinsics.checkNotNullParameter(status, "status");
        this.fullName = fullName;
        this.citizenship = citizenship;
        this.taxResidence = taxResidence;
        this.status = status;
    }

    public final Citizenship getCitizenship() {
        return this.citizenship;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final TaxReliefDocumentStatus getStatus() {
        return this.status;
    }

    public final TaxResidence getTaxResidence() {
        return this.taxResidence;
    }
}
