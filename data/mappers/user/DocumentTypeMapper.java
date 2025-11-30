package com.moneyfarm.data.mappers.user;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.user.Documents;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import com.moneyfarm.domain.mapper.Mapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentTypeMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/user/DocumentTypeMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/user/Documents$DocumentType;", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DocumentTypeMapper implements Mapper<Documents.DocumentType, DocumentEntityType> {

    /* compiled from: DocumentTypeMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Documents.DocumentType.values().length];
            try {
                iArr[Documents.DocumentType.JISA_APPLICATION_FORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Documents.DocumentType.EX_ANTE_REPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Documents.DocumentType.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Documents.DocumentType.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Documents.DocumentType.PIP_COST_SHEET_DOCUMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Documents.DocumentType.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Documents.DocumentType.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Documents.DocumentType.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Documents.DocumentType.SIPP_V2_KEY_FEATURES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Documents.DocumentType.SIPP_V2_PRE_SALE_ILLUSTRATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Documents.DocumentType.SIPP_V2_WELCOME_PACK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Documents.DocumentType.SIPP_V2_DISCLOSURE_ILLUSTRATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Documents.DocumentType.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Documents.DocumentType.W_8BEN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public DocumentEntityType mapFrom(Documents.DocumentType from) {
        switch (from == null ? -1 : WhenMappings.$EnumSwitchMapping$0[from.ordinal()]) {
            case -1:
                return DocumentEntityType.Unknown.INSTANCE;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return DocumentEntityType.JisaApplicationForm.INSTANCE;
            case 2:
                return DocumentEntityType.ExAnteReport.INSTANCE;
            case 3:
                return DocumentEntityType.ExAnteSuitabilityAssessmentReport.INSTANCE;
            case 4:
                return DocumentEntityType.ExAnteSuitabilityAndCostsAssessmentReport.INSTANCE;
            case 5:
                return DocumentEntityType.PipCostSheetDocument.INSTANCE;
            case 6:
                return DocumentEntityType.LifeInsuranceInvestmentLifeProposal.INSTANCE;
            case 7:
                return DocumentEntityType.LifeInsuranceContractKitMoneyfarm.INSTANCE;
            case 8:
                return DocumentEntityType.LifeInsuranceContractKitProposal.INSTANCE;
            case 9:
                return DocumentEntityType.SippV2KeyFeatures.INSTANCE;
            case 10:
                return DocumentEntityType.SippV2PreSaleIllustration.INSTANCE;
            case 11:
                return DocumentEntityType.SippV2WelcomePack.INSTANCE;
            case 12:
                return DocumentEntityType.SippV2DisclosureIllustration.INSTANCE;
            case 13:
                return DocumentEntityType.SippV2PostSaleTransferIllustration.INSTANCE;
            case 14:
                return DocumentEntityType.W8BenReport.INSTANCE;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Documents.DocumentType mapTo(DocumentEntityType to) {
        Intrinsics.checkNotNullParameter(to, "to");
        if (Intrinsics.areEqual(to, DocumentEntityType.JisaApplicationForm.INSTANCE)) {
            return Documents.DocumentType.JISA_APPLICATION_FORM;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.ExAnteReport.INSTANCE)) {
            return Documents.DocumentType.EX_ANTE_REPORT;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.ExAnteSuitabilityAssessmentReport.INSTANCE)) {
            return Documents.DocumentType.EX_ANTE_SUITABILITY_ASSESSMENT_REPORT;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.ExAnteSuitabilityAndCostsAssessmentReport.INSTANCE)) {
            return Documents.DocumentType.EX_ANTE_SUITABILITY_AND_COSTS_ASSESSMENT_REPORT;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.PipCostSheetDocument.INSTANCE)) {
            return Documents.DocumentType.PIP_COST_SHEET_DOCUMENT;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.LifeInsuranceInvestmentLifeProposal.INSTANCE)) {
            return Documents.DocumentType.LIFE_INSURANCE_INVESTMENT_LIFE_PROPOSAL;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.LifeInsuranceContractKitMoneyfarm.INSTANCE)) {
            return Documents.DocumentType.LIFE_INSURANCE_CONTRACT_KIT_MONEYFARM;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.LifeInsuranceContractKitProposal.INSTANCE)) {
            return Documents.DocumentType.LIFE_INSURANCE_CONTRACT_KIT_PROPOSAL;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.SippV2KeyFeatures.INSTANCE)) {
            return Documents.DocumentType.SIPP_V2_KEY_FEATURES;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.SippV2PreSaleIllustration.INSTANCE)) {
            return Documents.DocumentType.SIPP_V2_PRE_SALE_ILLUSTRATION;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.SippV2WelcomePack.INSTANCE)) {
            return Documents.DocumentType.SIPP_V2_WELCOME_PACK;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.SippV2DisclosureIllustration.INSTANCE)) {
            return Documents.DocumentType.SIPP_V2_DISCLOSURE_ILLUSTRATION;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.SippV2PostSaleTransferIllustration.INSTANCE)) {
            return Documents.DocumentType.SIPP_V2_POST_SALE_TRANSFER_ILLUSTRATION;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.W8BenReport.INSTANCE)) {
            return Documents.DocumentType.W_8BEN;
        }
        if (Intrinsics.areEqual(to, DocumentEntityType.Unknown.INSTANCE)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
