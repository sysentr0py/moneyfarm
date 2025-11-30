package com.moneyfarm.data.mappers.appointment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppointmentCategoryTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/appointment/AppointmentCategoryTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "", "Lcom/moneyfarm/domain/entities/appointment/AppointmentCommons$Category;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AppointmentCategoryTypeMapper implements Mapper<String, AppointmentCommons.Category> {

    /* compiled from: AppointmentCategoryTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppointmentCommons.Category.values().length];
            try {
                iArr[AppointmentCommons.Category.AdvisoryCall.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppointmentCommons.Category.CustomerInfo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppointmentCommons.Category.FirstCall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppointmentCommons.Category.GenericInfo.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppointmentCommons.Category.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public AppointmentCommons.Category mapFrom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        switch (from.hashCode()) {
            case -309196060:
                if (from.equals("generic-info")) {
                    return AppointmentCommons.Category.GenericInfo;
                }
                break;
            case -207489189:
                if (from.equals("first-call")) {
                    return AppointmentCommons.Category.FirstCall;
                }
                break;
            case 966627058:
                if (from.equals("advisory-call")) {
                    return AppointmentCommons.Category.AdvisoryCall;
                }
                break;
            case 2104836413:
                if (from.equals("customer-info")) {
                    return AppointmentCommons.Category.CustomerInfo;
                }
                break;
        }
        return AppointmentCommons.Category.Unknown;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public String mapTo(AppointmentCommons.Category to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int i = WhenMappings.$EnumSwitchMapping$0[to.ordinal()];
        if (i == 1) {
            return "advisory-call";
        }
        if (i == 2) {
            return "customer-info";
        }
        if (i == 3) {
            return "first-call";
        }
        if (i == 4) {
            return "generic-info";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "";
    }
}
