package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.user.IdentificationDocumentRequestTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentStatusMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentTypeMapper;
import com.moneyfarm.data.mappers.user.IdentificationDocumentsResponseMapper;
import com.moneyfarm.data.publicApi.user.IdentificationDocument;
import com.moneyfarm.data.publicApi.user.IdentificationDocumentsResponse;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: UserRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl$getUserIdentificationDocuments$2", f = "UserRepositoryImpl.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class UserRepositoryImpl$getUserIdentificationDocuments$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends IdentificationDocumentEntity>>, Object> {
    final /* synthetic */ List<IdentificationDocumentEntity.Type> $documentTypes;
    final /* synthetic */ IdentificationDocumentEntity.RequestType $requestType;
    final /* synthetic */ List<IdentificationDocumentEntity.Status> $status;
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserRepositoryImpl$getUserIdentificationDocuments$2(UserRepositoryImpl userRepositoryImpl, List<? extends IdentificationDocumentEntity.Status> list, List<? extends IdentificationDocumentEntity.Type> list2, IdentificationDocumentEntity.RequestType requestType, Continuation<? super UserRepositoryImpl$getUserIdentificationDocuments$2> continuation) {
        super(1, continuation);
        this.this$0 = userRepositoryImpl;
        this.$status = list;
        this.$documentTypes = list2;
        this.$requestType = requestType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRepositoryImpl$getUserIdentificationDocuments$2(this.this$0, this.$status, this.$documentTypes, this.$requestType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends IdentificationDocumentEntity>> continuation) {
        return invoke2((Continuation<? super List<IdentificationDocumentEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<IdentificationDocumentEntity>> continuation) {
        return ((UserRepositoryImpl$getUserIdentificationDocuments$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        ArrayList arrayList;
        ArrayList arrayList2;
        IdentificationDocumentRequestTypeMapper identificationDocumentRequestTypeMapper;
        IdentificationDocumentTypeMapper identificationDocumentTypeMapper;
        IdentificationDocumentStatusMapper identificationDocumentStatusMapper;
        IdentificationDocumentsResponseMapper identificationDocumentsResponseMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            List<IdentificationDocumentEntity.Status> list = this.$status;
            IdentificationDocument.RequestType requestType = null;
            if (list != null) {
                List<IdentificationDocumentEntity.Status> list2 = list;
                UserRepositoryImpl userRepositoryImpl = this.this$0;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (IdentificationDocumentEntity.Status status : list2) {
                    identificationDocumentStatusMapper = userRepositoryImpl.identificationDocumentStatusMapper;
                    arrayList3.add(identificationDocumentStatusMapper.mapTo(status));
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            List<IdentificationDocumentEntity.Type> list3 = this.$documentTypes;
            if (list3 != null) {
                List<IdentificationDocumentEntity.Type> list4 = list3;
                UserRepositoryImpl userRepositoryImpl2 = this.this$0;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                for (IdentificationDocumentEntity.Type type : list4) {
                    identificationDocumentTypeMapper = userRepositoryImpl2.identificationDocumentTypeMapper;
                    arrayList4.add(identificationDocumentTypeMapper.mapTo(type));
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            IdentificationDocumentEntity.RequestType requestType2 = this.$requestType;
            if (requestType2 != null) {
                identificationDocumentRequestTypeMapper = this.this$0.identificationDocumentRequestTypeMapper;
                requestType = identificationDocumentRequestTypeMapper.mapTo(requestType2);
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getUserIdentificationDocuments(arrayList, arrayList2, requestType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        identificationDocumentsResponseMapper = this.this$0.identificationDocumentsResponseMapper;
        return identificationDocumentsResponseMapper.mapFrom((IdentificationDocumentsResponse) obj);
    }
}
