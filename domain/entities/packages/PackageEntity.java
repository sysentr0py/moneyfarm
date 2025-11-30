package com.moneyfarm.domain.entities.packages;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PackageEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/packages/PackageEntity;", "", "type", "Lcom/moneyfarm/domain/entities/packages/PackageType;", "fromAmount", "Ljava/math/BigDecimal;", "toAmount", "<init>", "(Lcom/moneyfarm/domain/entities/packages/PackageType;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getType", "()Lcom/moneyfarm/domain/entities/packages/PackageType;", "getFromAmount", "()Ljava/math/BigDecimal;", "getToAmount", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PackageEntity {
    private final BigDecimal fromAmount;
    private final BigDecimal toAmount;
    private final PackageType type;

    public static /* synthetic */ PackageEntity copy$default(PackageEntity packageEntity, PackageType packageType, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
        if ((i & 1) != 0) {
            packageType = packageEntity.type;
        }
        if ((i & 2) != 0) {
            bigDecimal = packageEntity.fromAmount;
        }
        if ((i & 4) != 0) {
            bigDecimal2 = packageEntity.toAmount;
        }
        return packageEntity.copy(packageType, bigDecimal, bigDecimal2);
    }

    /* renamed from: component1, reason: from getter */
    public final PackageType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getFromAmount() {
        return this.fromAmount;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getToAmount() {
        return this.toAmount;
    }

    public final PackageEntity copy(PackageType type, BigDecimal fromAmount, BigDecimal toAmount) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fromAmount, "fromAmount");
        return new PackageEntity(type, fromAmount, toAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageEntity)) {
            return false;
        }
        PackageEntity packageEntity = (PackageEntity) other;
        return this.type == packageEntity.type && Intrinsics.areEqual(this.fromAmount, packageEntity.fromAmount) && Intrinsics.areEqual(this.toAmount, packageEntity.toAmount);
    }

    public int hashCode() {
        int hashCode = ((this.type.hashCode() * 31) + this.fromAmount.hashCode()) * 31;
        BigDecimal bigDecimal = this.toAmount;
        return hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode());
    }

    public String toString() {
        return "PackageEntity(type=" + this.type + ", fromAmount=" + this.fromAmount + ", toAmount=" + this.toAmount + ")";
    }

    public PackageEntity(PackageType type, BigDecimal fromAmount, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fromAmount, "fromAmount");
        this.type = type;
        this.fromAmount = fromAmount;
        this.toAmount = bigDecimal;
    }

    public final BigDecimal getFromAmount() {
        return this.fromAmount;
    }

    public final BigDecimal getToAmount() {
        return this.toAmount;
    }

    public final PackageType getType() {
        return this.type;
    }
}
