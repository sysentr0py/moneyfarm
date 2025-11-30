package com.moneyfarm.domain.repository;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.UserForm;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: ForeignTaxFormRepository.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H¦@¢\u0006\u0002\u0010\u0004J\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0014\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\"\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0016\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "", "userRequireSubmission", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserForm", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/UserForm;", "generateTaxDocument", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocument;", "documentType", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "(Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadDocument", "Ljava/io/File;", "uuid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitForm", "documentId", "instrumentIsEligible", "instrumentId", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface ForeignTaxFormRepository {
    Object downloadDocument(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends File>> continuation);

    Object generateTaxDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super Either<? extends MfErrorEntity, TaxReliefDocument>> continuation);

    Object getUserForm(Continuation<? super Either<? extends MfErrorEntity, UserForm>> continuation);

    Object instrumentIsEligible(String str, Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation);

    Object submitForm(String str, Continuation<? super Either<? extends MfErrorEntity, TaxReliefDocument>> continuation);

    Object userRequireSubmission(Continuation<? super Boolean> continuation);
}
