package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.user.DocumentTypeMapper;
import com.moneyfarm.data.mappers.user.DocumentsMapper;
import com.moneyfarm.data.publicApi.user.Documents;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl$getDocuments$2", f = "UserRepositoryImpl.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class UserRepositoryImpl$getDocuments$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends DocumentEntity>>, Object> {
    final /* synthetic */ Set<DocumentEntityType> $types;
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserRepositoryImpl$getDocuments$2(UserRepositoryImpl userRepositoryImpl, Set<? extends DocumentEntityType> set, Continuation<? super UserRepositoryImpl$getDocuments$2> continuation) {
        super(1, continuation);
        this.this$0 = userRepositoryImpl;
        this.$types = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRepositoryImpl$getDocuments$2(this.this$0, this.$types, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends DocumentEntity>> continuation) {
        return invoke2((Continuation<? super List<DocumentEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<DocumentEntity>> continuation) {
        return ((UserRepositoryImpl$getDocuments$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        ArrayList arrayList;
        DocumentTypeMapper documentTypeMapper;
        DocumentsMapper documentsMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            Set<DocumentEntityType> set = this.$types;
            if (set != null) {
                documentTypeMapper = this.this$0.documentTypeMapper;
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Documents.DocumentType mapTo = documentTypeMapper.mapTo((DocumentEntityType) it.next());
                    if (mapTo != null) {
                        arrayList2.add(mapTo);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((Documents.DocumentType) it2.next()).getQueryString());
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getDocuments(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        documentsMapper = this.this$0.documentsMapper;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it3 = iterable.iterator();
        while (it3.hasNext()) {
            arrayList5.add(documentsMapper.mapFrom((Documents.Document) it3.next()));
        }
        return arrayList5;
    }
}
