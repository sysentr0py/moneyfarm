package com.moneyfarm.domain.repository;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.entities.user.PersonalDetailsStatusEntity;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.TermsAndConditionsStatusEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: UserRepository.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0003H¦@¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0003H¦@¢\u0006\u0002\u0010\u0006J\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u000e\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0006J0\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n0\u00032\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H¦@¢\u0006\u0002\u0010\u0017JJ\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\n0\u00032\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH¦@¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\"0\u0003H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020$0\u0003H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0\u0003H¦@¢\u0006\u0002\u0010\u0006¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/repository/UserRepository;", "", "getUser", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserJWT", "", "getRequiredActions", "", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "setPhoneNumber", "Lcom/moneyfarm/domain/entities/Success;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUserLoggedIn", "", "getDocuments", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "types", "", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIdentificationDocuments", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "status", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "documentTypes", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "requestType", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPersonalDetailsUpdateStatus", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/domain/entities/user/TermsAndConditionsStatusEntity;", "getUserConsultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface UserRepository {
    Object getDocuments(Set<? extends DocumentEntityType> set, Continuation<? super Either<? extends MfErrorEntity, ? extends List<DocumentEntity>>> continuation);

    Object getPersonalDetailsUpdateStatus(Continuation<? super Either<? extends MfErrorEntity, ? extends PersonalDetailsStatusEntity>> continuation);

    Object getRequiredActions(Continuation<? super Either<? extends MfErrorEntity, ? extends List<RequiredActionEntity>>> continuation);

    Object getUser(Continuation<? super Either<? extends MfErrorEntity, UserEntity>> continuation);

    Object getUserConsultant(Continuation<? super Either<? extends MfErrorEntity, ConsultantEntity>> continuation);

    Object getUserIdentificationDocuments(List<? extends IdentificationDocumentEntity.Status> list, List<? extends IdentificationDocumentEntity.Type> list2, IdentificationDocumentEntity.RequestType requestType, Continuation<? super Either<? extends MfErrorEntity, ? extends List<IdentificationDocumentEntity>>> continuation);

    Object getUserJWT(Continuation<? super Either<? extends MfErrorEntity, String>> continuation);

    Object getUserTermsAndConditionsStatus(Continuation<? super Either<? extends MfErrorEntity, TermsAndConditionsStatusEntity>> continuation);

    Object isUserLoggedIn(Continuation<? super Boolean> continuation);

    Object setPhoneNumber(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation);
}
