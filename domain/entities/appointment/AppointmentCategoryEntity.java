package com.moneyfarm.domain.entities.appointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentCategoryEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/appointment/AppointmentCategoryEntity;", "", "category", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "types", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Type;", "immediateCallback", "", "<init>", "(Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;Ljava/util/List;Z)V", "getCategory", "()Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "getTypes", "()Ljava/util/List;", "getImmediateCallback", "()Z", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class AppointmentCategoryEntity {
    private final AppointmentCommons.Category category;
    private final boolean immediateCallback;
    private final List<AppointmentCommons.Type> types;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppointmentCategoryEntity copy$default(AppointmentCategoryEntity appointmentCategoryEntity, AppointmentCommons.Category category, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            category = appointmentCategoryEntity.category;
        }
        if ((i & 2) != 0) {
            list = appointmentCategoryEntity.types;
        }
        if ((i & 4) != 0) {
            z = appointmentCategoryEntity.immediateCallback;
        }
        return appointmentCategoryEntity.copy(category, list, z);
    }

    /* renamed from: component1, reason: from getter */
    public final AppointmentCommons.Category getCategory() {
        return this.category;
    }

    public final List<AppointmentCommons.Type> component2() {
        return this.types;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getImmediateCallback() {
        return this.immediateCallback;
    }

    public final AppointmentCategoryEntity copy(AppointmentCommons.Category category, List<? extends AppointmentCommons.Type> types, boolean immediateCallback) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(types, "types");
        return new AppointmentCategoryEntity(category, types, immediateCallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppointmentCategoryEntity)) {
            return false;
        }
        AppointmentCategoryEntity appointmentCategoryEntity = (AppointmentCategoryEntity) other;
        return this.category == appointmentCategoryEntity.category && Intrinsics.areEqual(this.types, appointmentCategoryEntity.types) && this.immediateCallback == appointmentCategoryEntity.immediateCallback;
    }

    public int hashCode() {
        return (((this.category.hashCode() * 31) + this.types.hashCode()) * 31) + Boolean.hashCode(this.immediateCallback);
    }

    public String toString() {
        return "AppointmentCategoryEntity(category=" + this.category + ", types=" + this.types + ", immediateCallback=" + this.immediateCallback + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppointmentCategoryEntity(AppointmentCommons.Category category, List<? extends AppointmentCommons.Type> types, boolean z) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(types, "types");
        this.category = category;
        this.types = types;
        this.immediateCallback = z;
    }

    public final AppointmentCommons.Category getCategory() {
        return this.category;
    }

    public final boolean getImmediateCallback() {
        return this.immediateCallback;
    }

    public final List<AppointmentCommons.Type> getTypes() {
        return this.types;
    }
}
