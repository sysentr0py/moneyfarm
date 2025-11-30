package com.moneyfarm.domain.entities.product;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: XOProductEntity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "", "value", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "portfolioType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "<init>", "(Ljava/lang/String;ILcom/moneyfarm/domain/entities/product/ProductEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;)V", "getPortfolioType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "Isa", "Gia", "invoke", "Companion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class XOProductEntity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ XOProductEntity[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final PortfolioTypeEntity portfolioType;
    private final ProductEntity value;
    public static final XOProductEntity Isa = new XOProductEntity("Isa", 0, ProductEntity.IsaExecutionOnly, PortfolioTypeEntity.ISA);
    public static final XOProductEntity Gia = new XOProductEntity("Gia", 1, ProductEntity.GiaExecutionOnly, PortfolioTypeEntity.GIA);

    private static final /* synthetic */ XOProductEntity[] $values() {
        return new XOProductEntity[]{Isa, Gia};
    }

    public static EnumEntries<XOProductEntity> getEntries() {
        return $ENTRIES;
    }

    public static XOProductEntity valueOf(String str) {
        return (XOProductEntity) Enum.valueOf(XOProductEntity.class, str);
    }

    public static XOProductEntity[] values() {
        return (XOProductEntity[]) $VALUES.clone();
    }

    private XOProductEntity(String str, int i, ProductEntity productEntity, PortfolioTypeEntity portfolioTypeEntity) {
        this.value = productEntity;
        this.portfolioType = portfolioTypeEntity;
    }

    public final PortfolioTypeEntity getPortfolioType() {
        return this.portfolioType;
    }

    static {
        XOProductEntity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* renamed from: invoke, reason: from getter */
    public final ProductEntity getValue() {
        return this.value;
    }

    /* compiled from: XOProductEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/domain/entities/product/XOProductEntity$Companion;", "", "<init>", "()V", "fromProductEntity", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "entity", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "fromXoPortfolioType", "type", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final XOProductEntity fromProductEntity(ProductEntity entity) {
            Object obj;
            Intrinsics.checkNotNullParameter(entity, "entity");
            Iterator<E> it = XOProductEntity.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((XOProductEntity) obj).value == entity) {
                    break;
                }
            }
            return (XOProductEntity) obj;
        }

        public final XOProductEntity fromXoPortfolioType(PortfolioTypeEntity type) {
            Object obj;
            Intrinsics.checkNotNullParameter(type, "type");
            Iterator<E> it = XOProductEntity.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((XOProductEntity) obj).getPortfolioType() == type) {
                    break;
                }
            }
            return (XOProductEntity) obj;
        }
    }
}
