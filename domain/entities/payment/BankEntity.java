package com.moneyfarm.domain.entities.payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/domain/entities/payment/BankEntity;", "Landroid/os/Parcelable;", "name", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getName", "()Ljava/lang/String;", "describeContents", "", "describeContents-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@JvmInline
/* loaded from: classes9.dex */
public final class BankEntity implements Parcelable {
    public static final Parcelable.Creator<BankEntity> CREATOR = new Creator();
    private final String name;

    /* compiled from: BankEntity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Creator implements Parcelable.Creator<BankEntity> {
        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BankEntity createFromParcel(Parcel parcel) {
            return BankEntity.m11214boximpl(m11223createFromParcel2Q9cVcI(parcel));
        }

        /* renamed from: createFromParcel-2Q9cVcI, reason: not valid java name */
        public final String m11223createFromParcel2Q9cVcI(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return BankEntity.m11215constructorimpl(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankEntity[] newArray(int i) {
            return new BankEntity[i];
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BankEntity m11214boximpl(String str) {
        return new BankEntity(str);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m11215constructorimpl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return name;
    }

    /* renamed from: describeContents-impl, reason: not valid java name */
    public static final int m11216describeContentsimpl(String str) {
        return 0;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m11217equalsimpl(String str, Object obj) {
        return (obj instanceof BankEntity) && Intrinsics.areEqual(str, ((BankEntity) obj).m11222unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m11218equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m11219hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m11220toStringimpl(String str) {
        return "BankEntity(name=" + str + ")";
    }

    /* renamed from: writeToParcel-impl, reason: not valid java name */
    public static final void m11221writeToParcelimpl(String str, Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(str);
    }

    public boolean equals(Object obj) {
        return m11217equalsimpl(this.name, obj);
    }

    public int hashCode() {
        return m11219hashCodeimpl(this.name);
    }

    public String toString() {
        return m11220toStringimpl(this.name);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m11222unboximpl() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return m11216describeContentsimpl(this.name);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        m11221writeToParcelimpl(this.name, dest, i);
    }

    private /* synthetic */ BankEntity(String str) {
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }
}
