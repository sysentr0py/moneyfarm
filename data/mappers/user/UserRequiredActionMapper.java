package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.RequiredAction;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserRequiredActionMapper.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/user/UserRequiredActionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/RequiredAction;", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "<init>", "()V", "supportedResourceId", "", "", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity$ResourceId;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UserRequiredActionMapper implements Mapper<RequiredAction, RequiredActionEntity> {
    private final Map<String, RequiredActionEntity.ResourceId> supportedResourceId = MapsKt.mapOf(TuplesKt.to("investor-profile-filled-questionnaire", RequiredActionEntity.ResourceId.InvestorProfileQuestionnaire.INSTANCE), TuplesKt.to("anti-money-laundering-filled-questionnaire", RequiredActionEntity.ResourceId.AntiMoneyLaunderingQuestionnaire.INSTANCE), TuplesKt.to("mifid2-tax-citizenship-update", RequiredActionEntity.ResourceId.PersonalDetailsTaxCitizenshipUpdate.INSTANCE), TuplesKt.to("suitability-assessment-review", RequiredActionEntity.ResourceId.SuitabilityAssessmentReview.INSTANCE), TuplesKt.to("w-8ben", RequiredActionEntity.ResourceId.W8BenForm.INSTANCE));

    /* compiled from: UserRequiredActionMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequiredAction.ClaimType.values().length];
            try {
                iArr[RequiredAction.ClaimType.Required.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequiredAction.ClaimType.Warning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public RequiredActionEntity mapFrom(RequiredAction from) {
        RequiredActionEntity.ClaimType claimType;
        Intrinsics.checkNotNullParameter(from, "from");
        RequiredActionEntity.ResourceId resourceId = this.supportedResourceId.get(from.getResourceId());
        if (resourceId == null) {
            return null;
        }
        Long parseServerDateToLong = MfDateUtils.INSTANCE.parseServerDateToLong(from.getDueDate());
        long longValue = parseServerDateToLong != null ? parseServerDateToLong.longValue() : 0L;
        RequiredAction.ClaimType claim = from.getClaim();
        int i = claim == null ? -1 : WhenMappings.$EnumSwitchMapping$0[claim.ordinal()];
        if (i == -1) {
            claimType = RequiredActionEntity.ClaimType.Undefined;
        } else if (i == 1) {
            claimType = RequiredActionEntity.ClaimType.Required;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            claimType = RequiredActionEntity.ClaimType.Warning;
        }
        return new RequiredActionEntity(resourceId, longValue, claimType);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public RequiredAction mapTo(RequiredActionEntity to) {
        throw new IllegalStateException("The mapTo is not supported");
    }
}
