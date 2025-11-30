package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioComponentEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity;", "", "id", "", "weight", "", "type", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity$ComponentType;", "<init>", "(Ljava/lang/String;FLcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity$ComponentType;)V", "getId", "()Ljava/lang/String;", "getWeight", "()F", "getType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity$ComponentType;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "ComponentType", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioComponentEntity {
    private final String id;
    private final ComponentType type;
    private final float weight;

    public static /* synthetic */ PortfolioComponentEntity copy$default(PortfolioComponentEntity portfolioComponentEntity, String str, float f, ComponentType componentType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioComponentEntity.id;
        }
        if ((i & 2) != 0) {
            f = portfolioComponentEntity.weight;
        }
        if ((i & 4) != 0) {
            componentType = portfolioComponentEntity.type;
        }
        return portfolioComponentEntity.copy(str, f, componentType);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final float getWeight() {
        return this.weight;
    }

    /* renamed from: component3, reason: from getter */
    public final ComponentType getType() {
        return this.type;
    }

    public final PortfolioComponentEntity copy(String id, float weight, ComponentType type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PortfolioComponentEntity(id, weight, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioComponentEntity)) {
            return false;
        }
        PortfolioComponentEntity portfolioComponentEntity = (PortfolioComponentEntity) other;
        return Intrinsics.areEqual(this.id, portfolioComponentEntity.id) && Float.compare(this.weight, portfolioComponentEntity.weight) == 0 && this.type == portfolioComponentEntity.type;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Float.hashCode(this.weight)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "PortfolioComponentEntity(id=" + this.id + ", weight=" + this.weight + ", type=" + this.type + ")";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PortfolioComponentEntity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity$ComponentType;", "", "<init>", "(Ljava/lang/String;I)V", "Core", "Satellite", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ComponentType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ComponentType[] $VALUES;
        public static final ComponentType Core = new ComponentType("Core", 0);
        public static final ComponentType Satellite = new ComponentType("Satellite", 1);

        private static final /* synthetic */ ComponentType[] $values() {
            return new ComponentType[]{Core, Satellite};
        }

        public static EnumEntries<ComponentType> getEntries() {
            return $ENTRIES;
        }

        public static ComponentType valueOf(String str) {
            return (ComponentType) Enum.valueOf(ComponentType.class, str);
        }

        public static ComponentType[] values() {
            return (ComponentType[]) $VALUES.clone();
        }

        static {
            ComponentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ComponentType(String str, int i) {
        }
    }

    public PortfolioComponentEntity(String id, float f, ComponentType type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.weight = f;
        this.type = type;
    }

    public final String getId() {
        return this.id;
    }

    public final ComponentType getType() {
        return this.type;
    }

    public final float getWeight() {
        return this.weight;
    }
}
