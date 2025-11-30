package com.moneyfarm.domain.entities.user;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConsultantEntity.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "", "id", "", "name", "surname", "jobTitle", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "contactEmail", "bookingUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getSurname", "getJobTitle", "getPhoneNumber", "getContactEmail", "getBookingUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class ConsultantEntity {
    private final String bookingUrl;
    private final String contactEmail;
    private final String id;
    private final String jobTitle;
    private final String name;
    private final String phoneNumber;
    private final String surname;

    public static /* synthetic */ ConsultantEntity copy$default(ConsultantEntity consultantEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = consultantEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = consultantEntity.name;
        }
        if ((i & 4) != 0) {
            str3 = consultantEntity.surname;
        }
        if ((i & 8) != 0) {
            str4 = consultantEntity.jobTitle;
        }
        if ((i & 16) != 0) {
            str5 = consultantEntity.phoneNumber;
        }
        if ((i & 32) != 0) {
            str6 = consultantEntity.contactEmail;
        }
        if ((i & 64) != 0) {
            str7 = consultantEntity.bookingUrl;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return consultantEntity.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSurname() {
        return this.surname;
    }

    /* renamed from: component4, reason: from getter */
    public final String getJobTitle() {
        return this.jobTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* renamed from: component6, reason: from getter */
    public final String getContactEmail() {
        return this.contactEmail;
    }

    /* renamed from: component7, reason: from getter */
    public final String getBookingUrl() {
        return this.bookingUrl;
    }

    public final ConsultantEntity copy(String id, String name, String surname, String jobTitle, String phoneNumber, String contactEmail, String bookingUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(jobTitle, "jobTitle");
        Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
        return new ConsultantEntity(id, name, surname, jobTitle, phoneNumber, contactEmail, bookingUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsultantEntity)) {
            return false;
        }
        ConsultantEntity consultantEntity = (ConsultantEntity) other;
        return Intrinsics.areEqual(this.id, consultantEntity.id) && Intrinsics.areEqual(this.name, consultantEntity.name) && Intrinsics.areEqual(this.surname, consultantEntity.surname) && Intrinsics.areEqual(this.jobTitle, consultantEntity.jobTitle) && Intrinsics.areEqual(this.phoneNumber, consultantEntity.phoneNumber) && Intrinsics.areEqual(this.contactEmail, consultantEntity.contactEmail) && Intrinsics.areEqual(this.bookingUrl, consultantEntity.bookingUrl);
    }

    public int hashCode() {
        int hashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.surname.hashCode()) * 31) + this.jobTitle.hashCode()) * 31;
        String str = this.phoneNumber;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.contactEmail.hashCode()) * 31;
        String str2 = this.bookingUrl;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ConsultantEntity(id=" + this.id + ", name=" + this.name + ", surname=" + this.surname + ", jobTitle=" + this.jobTitle + ", phoneNumber=" + this.phoneNumber + ", contactEmail=" + this.contactEmail + ", bookingUrl=" + this.bookingUrl + ")";
    }

    public ConsultantEntity(String id, String name, String surname, String jobTitle, String str, String contactEmail, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(jobTitle, "jobTitle");
        Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.jobTitle = jobTitle;
        this.phoneNumber = str;
        this.contactEmail = contactEmail;
        this.bookingUrl = str2;
    }

    public final String getBookingUrl() {
        return this.bookingUrl;
    }

    public final String getContactEmail() {
        return this.contactEmail;
    }

    public final String getId() {
        return this.id;
    }

    public final String getJobTitle() {
        return this.jobTitle;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getSurname() {
        return this.surname;
    }
}
